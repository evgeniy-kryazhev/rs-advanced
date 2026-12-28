package dev.rsadvanced.mixin.client;

import dev.emi.emi.api.stack.EmiStack;
import dev.rsadvanced.client.CellViewerItems;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "dev.emi.emi.api.stack.ItemEmiStack", remap = false)
public abstract class EmiCellResourceOverlayMixin {
    // EMI caches only the baked model in a batch. Its normal item path also draws our resource.
    @Inject(method = "isUnbatchable", at = @At("HEAD"), cancellable = true, require = 0)
    private void rsadvanced$renderCellsIndividually(CallbackInfoReturnable<Boolean> callback) {
        var stack = (EmiStack) (Object) this;
        if (CellViewerItems.isCell(stack.getKey())) {
            callback.setReturnValue(true);
        }
    }
}
