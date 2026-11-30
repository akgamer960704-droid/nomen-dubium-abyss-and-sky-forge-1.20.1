# Nomen Dubium: Abyss & Sky (Forge 1.20.1)

A standalone Minecraft Forge 1.20.1 addon for **Nomen Dubium** (`1.0.7+`) that adds **9 new modular Chimera parts** (3 aquatic Mosasaurus parts, 3 aquatic Megalodon parts, and 3 avian Quetzalcoatlus parts), complete with articulated living & skeletal models, Fruit of Life color-palette support, Paleontology Table excavation drops, and custom swimming/flight abilities.

## Added Parts (3 Parts Per Creature)

### Mosasaurus (Aquatic)
- **Mosasaurus Body Fossil:** Streamlined marine reptile torso with 4 animated paddle flippers. Amphibious; grants underwater breathing, Dolphin's Grace to riders, and smooth 3D pitch swimming.
- **Mosasaurus Skull Fossil:** Elongated snapping jaws. Mounted left-click performs a **Snap Lunge**.
- **Mosasaurus Tail Fossil:** Serpentine vertical fluke tail. Boosts swim speed and sweeps nearby enemies underwater.

### Megalodon (Aquatic)
- **Megalodon Body Fossil:** Torpedo apex shark torso with giant dorsal fin, pectoral fins, and gill slits. Fastest underwater mount with high armor, Water Breathing, and 3D pitch swimming.
- **Megalodon Jaw Fossil:** Massive serrated shark jaws. Mounted left-click performs an **Apex Frenzy Chomp** inflicting bleed (Wither) and a short speed burst.
- **Megalodon Tail Fossil:** Tall crescent caudal fin. Strongest aquatic propulsion bonus + attack damage bonus.

### Quetzalcoatlus (Avian)
- **Quetzalcoatlus Body Fossil:** Azhdarchid pterosaur body with massive wings that fold on the ground and spread wide to flap in the air. Immune to fall damage; glides smoothly and taps Spacebar midair for powered wing-flap flight lift.
- **Quetzalcoatlus Skull Fossil:** Towering neck, tall cranial crest, and spear beak. Mounted left-click performs a long-reach **Spear Strike**.
- **Quetzalcoatlus Tail Fossil:** Pointed aerodynamic stabilizer tail. Grants fall immunity and gentle gliding to any Chimera body.

## Compiling on GitHub Actions
1. Create a new GitHub repository and upload all extracted files from this folder (preserving the `.github/workflows/build.yml` path).
2. Open the **Actions** tab on GitHub — the **Build Forge 1.20.1 Mod** workflow runs automatically on every push (or trigger it manually via **Run workflow**).
3. Download the compiled `nd_abyss_sky-forge-1.20.1-1.0.0.jar` from the workflow **Artifacts** section.
4. Drop the `.jar` into your Minecraft Forge 1.20.1 `mods/` folder alongside **Nomen Dubium 1.0.7** and **KnightLib**.
