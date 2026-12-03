For multiplayer, install this mod on the SERVER as well as on the client.
The immortality logic is server-side mixin code. Installing only on a client
does not protect the player on a remote server.

HOW IMMORTALITY WORKS
The full set is required:
- Infinity Helmet
- Infinity Chestplate
- Infinity Leggings
- Infinity Boots

While all four exact Infinity items are equipped:
- PlayerEntity.damage is cancelled (all normal damage sources, including void).
- Entity.kill is cancelled for that player (the vanilla /kill command path).

This does not make a player immune to server operators removing the player,
kicking/banning them, shutting down the server, external plugins/mods forcibly
discarding the player entity, or editing player data. No ordinary mod can
guarantee survival against arbitrary server-side administrative actions.

GETTING THE ARMOR
The four pieces are in the Combat creative tab. For survival crafting,
recipes are not included in this starter project.

TEXTURES
- assets/minecraft/textures/models/armor/infinity_layer_1.png
- assets/minecraft/textures/models/armor/infinity_layer_2.png
- assets/infinityarmor/textures/item/*.png

COMPATIBILITY
The Gradle files use the exact version values supplied by the user. This ZIP
contains a full source project and not a prebuilt JAR. Run Gradle locally to
produce the JAR. A successful compile has not been independently confirmed
inside the user's environment. If compilation reports errors, share the
complete build output.

NOTE ABOUT THE RENDERER
The client feature renderer adds a custom 3D armor overlay. Leggings and boots
use separate model instances so the boot geometry does not overlap the full
legging shell. Vanilla also has its built-in ArmorFeatureRenderer; visually
check for overlap in-game with your exact Fabric API runtime. If you see a
double shell, remove the feature-renderer registration and rely on vanilla
armor rendering (the textures and armor mechanics continue to work).
