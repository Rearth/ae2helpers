package rearth.ae2helpers.util;

import appeng.api.crafting.IPatternDetails;
import appeng.api.upgrades.IUpgradeInventory;

// this basically replaces IUpgradeableObject to ensure compatibility with other mods that also add an upgrade slot
public interface IPatternProviderUpgradeHost {
    IUpgradeInventory ae2helpers$getUpgradeInventory();
    
    // remembers what the import card should fetch after a pattern was pushed "crafts" times
    void ae2helpers$expectResults(IPatternDetails details, long crafts);
}