package rearth.ae2helpers.mixin.importcard;

import appeng.api.crafting.IPatternDetails;
import appeng.api.stacks.KeyCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import rearth.ae2helpers.util.IPatternProviderUpgradeHost;

// InsaneAE's bulk push (used by its Quantum CPU) does not go through pushPattern, so the results have to be noted here
@Pseudo
@Mixin(targets = "jp.main.taikun.insaneae.provider.InsanePatternProviderLogic", remap = false)
public abstract class InsaneAePatternProviderMixin {
    
    @Inject(method = "pushPatternBulk", at = @At("RETURN"), require = 0)
    private void ae2helpers$onPushPatternBulk(IPatternDetails details, KeyCounter[] inputs, long times, CallbackInfoReturnable<Long> cir) {
        ((IPatternProviderUpgradeHost) this).ae2helpers$expectResults(details, cir.getReturnValueJ());
    }
}
