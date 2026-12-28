package dev.rsadvanced.test.client;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.ingredients.rendering.BatchRenderElement;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public final class JeiCellClientCheck extends CellViewerClientCheck {
    private static IJeiRuntime runtime;

    // The JVM may verify every adapter while linking the selector, even without JEI installed.
    @JeiPlugin
    public static final class Plugin implements IModPlugin {
        @Override
        public ResourceLocation getPluginUid() {
            return ResourceLocation.parse("rsadvanced_test:cell_icons");
        }

        @Override
        public void onRuntimeAvailable(IJeiRuntime jei) {
            runtime = jei;
        }

        @Override
        public void onRuntimeUnavailable() {
            runtime = null;
        }
    }

    @Override
    boolean ready() {
        return runtime != null && runtime.getIngredientListOverlay().isListDisplayed();
    }

    @Override
    void search(String text) {
        runtime.getIngredientFilter().setFilterText(text);
    }

    @Override
    Collection<ItemStack> entries() {
        return runtime.getIngredientFilter().getFilteredIngredients(VanillaTypes.ITEM_STACK);
    }

    @Override
    void render(GuiGraphics graphics, List<ItemStack> cells, int startX, int spacing) {
        var elements = new ArrayList<BatchRenderElement<ItemStack>>();
        for (int index = 0; index < cells.size(); index++) {
            elements.add(new BatchRenderElement<>(cells.get(index), startX + index * spacing, VIEWER_Y));
        }
        runtime.getIngredientManager().getIngredientRenderer(VanillaTypes.ITEM_STACK).renderBatch(graphics, elements);
    }
}
