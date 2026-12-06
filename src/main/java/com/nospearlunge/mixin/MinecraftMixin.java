package com.nospearlunge.mixin;

import com.nospearlunge.NoSpearLungeClient;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
	@Shadow
	public LocalPlayer player;

	@Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
	private void nospearlunge$blockFullChargeSpearLunge(CallbackInfoReturnable<Boolean> cir) {
		LocalPlayer currentPlayer = this.player;
		if (currentPlayer == null) {
			return;
		}

		ItemStack heldItem = currentPlayer.getMainHandItem();
		if (NoSpearLungeClient.shouldBlockAttack(currentPlayer, heldItem)) {
			currentPlayer.displayClientMessage(
				Component.literal("Spear swap required to lunge!").withStyle(ChatFormatting.YELLOW),
				true
			);
			cir.setReturnValue(false);
		}
	}
}
