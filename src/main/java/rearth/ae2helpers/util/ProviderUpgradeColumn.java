package rearth.ae2helpers.util;

import net.neoforged.fml.ModList;

public final class ProviderUpgradeColumn {
    
    private ProviderUpgradeColumn() {
    }
    
    // these add an upgrade column to pattern providers, which the import card slot then joins instead of overlapping it
    public static boolean addedByOtherMod() {
        return ModList.get().isLoaded("appflux") || ModList.get().isLoaded("extendedae_plus");
    }
}
