package rearth.ae2helpers.mixin.importcard;

import appeng.api.upgrades.IUpgradeInventory;
import appeng.client.gui.Tooltip;
import appeng.client.gui.widgets.UpgradesPanel;
import appeng.menu.slot.AppEngSlot;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import rearth.ae2helpers.ae2helpers;

import java.util.ArrayList;
import java.util.List;

// lists the import card under "Compatible Upgrades" when its slot shares a column with another mod's slots
@Mixin(value = UpgradesPanel.class, remap = false)
public abstract class UpgradesPanelMixin {
    
    @Shadow @Final private List<Slot> slots;
    
    @Inject(method = "getTooltip", at = @At("RETURN"), cancellable = true)
    private void ae2helpers$listImportCard(int mouseX, int mouseY, CallbackInfoReturnable<Tooltip> cir) {
        var tooltip = cir.getReturnValue();
        // our own panel only has the one slot and builds its list itself
        if (tooltip == null || slots.size() < 2) return;
        
        var card = ae2helpers.RESULT_IMPORT_CARD.get();
        for (var slot : slots) {
            if (slot instanceof AppEngSlot upgradeSlot
                  && upgradeSlot.getInventory() instanceof IUpgradeInventory inventory
                  && inventory.getUpgradableItem().asItem() == card) {
                List<Component> lines = new ArrayList<>(tooltip.getContent());
                lines.add(card.getDescription().copy().append(" (1)"));
                cir.setReturnValue(new Tooltip(lines));
                return;
            }
        }
    }
}
