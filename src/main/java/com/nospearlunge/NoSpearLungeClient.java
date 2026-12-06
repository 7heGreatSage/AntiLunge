package com.nospearlunge;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.lwjgl.glfw.GLFW;

public class NoSpearLungeClient implements ClientModInitializer {
	public static final String MOD_ID = "nospearlunge";

	private static final ResourceKey<Enchantment> LUNGE_KEY = ResourceKey.create(
		Registries.ENCHANTMENT,
		Identifier.withDefaultNamespace("lunge")
	);

	private static final KeyMapping.Category KEY_CATEGORY = KeyMapping.Category.register(
		Identifier.fromNamespaceAndPath(MOD_ID, "main")
	);

	private static KeyMapping toggleKey;
	private static boolean enabled = true;

	@Override
	public void onInitializeClient() {
		toggleKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
			"key.nospearlunge.toggle",
			InputConstants.Type.KEYSYM,
			GLFW.GLFW_KEY_G,
			KEY_CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (toggleKey.consumeClick()) {
				enabled = !enabled;
				if (client.player != null) {
					Component msg = enabled
						? Component.literal("No Spear Lunge: ON (Spear swap required)").withStyle(ChatFormatting.GREEN)
						: Component.literal("No Spear Lunge: OFF").withStyle(ChatFormatting.RED);
					client.player.displayClientMessage(msg, true);
				}
			}
		});
	}

	public static boolean isEnabled() {
		return enabled;
	}

	public static boolean shouldBlockAttack(LocalPlayer player, ItemStack stack) {
		if (!enabled || stack.isEmpty() || !stack.is(ItemTags.SPEARS)) {
			return false;
		}
		if (!hasLungeEnchantment(stack)) {
			return false;
		}
		return player.getAttackStrengthScale(0.5F) >= 1.0F;
	}

	private static boolean hasLungeEnchantment(ItemStack stack) {
		ItemEnchantments enchantments = stack.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
		for (Holder<Enchantment> holder : enchantments.keySet()) {
			if (holder.is(LUNGE_KEY)) {
				return true;
			}
		}
		return false;
	}
}
