# No Spear Lunge (Fabric 1.21.11)

A client-side Fabric mod for Minecraft **1.21.11** that prevents left-click attacks with a **fully charged Lunge spear** so you can only trigger Lunge via **spear swapping**.

## Features
- Blocks `startAttack` when holding a Spear (`minecraft:spears`) enchanted with **Lunge** (`minecraft:lunge`) at full attack charge (`getAttackStrengthScale(0.5F) >= 1.0F`).
- Leaves **spear swapping** (attacking with another item/fist and swapping to the spear) and right-click **charge attacks** working normally.
- Includes a **Toggle Keybind** (default: `G`, rebindable in **Options -> Controls -> Key Binds -> No Spear Lunge**) with action-bar status feedback.

## How to Build the `.jar`
1. Make sure **Java 21** and **Gradle 8.14+** (or IntelliJ IDEA) are installed.
2. Open a terminal in this folder and run:
   ```bash
   gradle build
   ```
   (Or import the project in IntelliJ IDEA and run the `build` Gradle task.)
3. Grab the compiled `.jar` from `build/libs/no-spear-lunge-1.0.0.jar` and place it in your `.minecraft/mods/` folder alongside **Fabric API** (`0.141.3+1.21.11` or compatible `1.21.11` build).
