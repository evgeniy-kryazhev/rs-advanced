package dev.rsadvanced.mixin.client;

import dev.rsadvanced.client.CellResourceOverlay;
import java.util.List;
import mezz.jei.api.ingredients.rendering.BatchRenderElement;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "mezz.jei.library.render.ItemStackRenderer", remap = false)
public abstract class JeiCellResourceOverlayMixin {
    // JEI bypasses GuiGraphics.renderItem for batched models. Wait until it has flushed both lighting groups.
    @Inject(method = "renderBatch", at = @At("TAIL"), require = 0)
    private void rsadvanced$renderCellResources(GuiGraphics graphics, List<BatchRenderElement<ItemStack>> elements,
                                               CallbackInfo callback) {
        for (var element : elements) {
            CellResourceOverlay.render(graphics, element.ingredient(), element.x(), element.y());
        }
    }
}
