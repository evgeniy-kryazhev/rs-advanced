package dev.rsadvanced.client.rei;

import dev.rsadvanced.client.CellResourceOverlay;
import dev.rsadvanced.client.CellViewerItems;
import dev.rsadvanced.content.AdvancedComponents;
import java.util.Objects;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.entry.renderer.EntryRendererRegistry;
import me.shedaniel.rei.api.client.entry.renderer.ForwardingEntryRenderer;
import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.common.entry.EntryStack;
import me.shedaniel.rei.api.common.entry.comparison.ItemComparatorRegistry;
import me.shedaniel.rei.api.common.entry.type.VanillaEntryTypes;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public class RSAdvancedReiPlugin implements REIClientPlugin {
    @Override
    public void registerItemComparators(ItemComparatorRegistry registry) {
        for (var item : CellViewerItems.all()) {
            registry.register((context, stack) -> Objects.hashCode(stack.get(AdvancedComponents.CELL_DEFINITION.get())), item);
        }
    }

    @Override
    public void registerEntryRenderers(EntryRendererRegistry registry) {
        registry.register(VanillaEntryTypes.ITEM, (entry, previous) -> {
            if (!CellViewerItems.isCell(entry.getValue().getItem())) {
                return previous;
            }
            return new ForwardingEntryRenderer<ItemStack>(previous) {
                @Override
                public void render(EntryStack<ItemStack> stack, GuiGraphics graphics, Rectangle bounds,
                                   int mouseX, int mouseY, float delta) {
                    super.render(stack, graphics, bounds, mouseX, mouseY, delta);
                    graphics.pose().pushPose();
                    try {
                        // REI already translates to the item's depth and allows nonstandard slot sizes.
                        graphics.pose().translate(bounds.x, bounds.y, -150);
                        graphics.pose().scale(bounds.width / 16F, bounds.height / 16F, 1);
                        CellResourceOverlay.render(graphics, stack.getValue(), 0, 0);
                    } finally {
                        graphics.pose().popPose();
                    }
                }
            };
        });
    }
}
