# Backrooms Furniture and Blocks: NeoForge 1.21.1 port
Original Bedrock add-on by Elytheartist (translation by TF Studios). Get permission before sharing this port.

## Build
1. Install JDK 21 (for example from https://adoptium.net).
2. Unzip, open a terminal in this folder.
3. Windows: `gradlew.bat build`   Mac/Linux: `sh gradlew build`
4. The mod is `build/libs/backroomsfurniture-neoforge-1.21.1-1.0.0.jar`. Put it in your `mods` folder (NeoForge 21.1).

The first build downloads Minecraft and NeoForge and can take a while.

## Changes from the add-on
- The 47 entity props (sofas, beds, signs and so on) are now blocks in one block space. 
  Large ones overlap neighbouring blocks visually, but their hitbox stays within their own space.
- The 14 sofas/thrones that were rideable can be sat on (right-click with an empty hand).
- The retextured base game blocks from the resource pack are separate blocks named "... (Backrooms)", with their own creative tab.
- Blocks drop themselves when broken.
- Walls behave like fences.
- Costume pieces are armour with custom models.
