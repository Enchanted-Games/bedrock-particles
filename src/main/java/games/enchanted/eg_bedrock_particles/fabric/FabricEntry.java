//? if fabric {
package games.enchanted.eg_bedrock_particles.fabric;

import games.enchanted.eg_bedrock_particles.common.ModEntry;
import net.fabricmc.api.ModInitializer;

public class FabricEntry implements ModInitializer {
    @Override
    public void onInitialize() {
        ModEntry.init();
    }
}
//?}