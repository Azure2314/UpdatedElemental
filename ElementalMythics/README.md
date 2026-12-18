# ElementalMythics (Paper 1.21.11)

Java 21 Maven plugin project. GitHub Actions builds `ElementalMythics/target/ElementalMythics.jar` and packages the resource pack.

## Build

1. Upload the contents of this ZIP to the root of your GitHub repository, keeping the `.github/workflows/build.yml` folder.
2. Open **Actions** and run **Build ElementalMythics** (or push a commit to `main`).
3. Open the successful run and download the `ElementalMythics-Build` artifact. It contains the plugin JAR and resource-pack ZIP.

## Update an existing server

Stop the server, replace only `plugins/ElementalMythics.jar` with the newly built JAR, then start the server. Do **not** delete `plugins/ElementalMythics/` or its `data.yml`; the plugin continues using the existing saved claims, cooldowns, counters, and trust data. Back up the folder before updating as a precaution.

`/unwield <player>` is an operator command. It removes mythic weapons found in that online player's inventory and releases the corresponding claims so those weapons can be crafted again.

The ritual duration is 25 minutes. Existing configs still set to the old 1200-second default are upgraded to 1500 seconds on the next ritual start.
