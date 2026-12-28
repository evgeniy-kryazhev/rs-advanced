package dev.rsadvanced.client.jei;

import dev.rsadvanced.RSAdvanced;
import dev.rsadvanced.client.CellViewerItems;
import dev.rsadvanced.content.AdvancedComponents;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.ingredients.subtypes.ISubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.registration.ISubtypeRegistration;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

@JeiPlugin
public final class RSAdvancedJeiPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return RSAdvanced.id("infinite_cells");
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        var interpreter = new CellSubtypeInterpreter();
        for (var item : CellViewerItems.all()) {
            registration.registerSubtypeInterpreter(item, interpreter);
        }
    }

    private static final class CellSubtypeInterpreter implements ISubtypeInterpreter<ItemStack> {
        @Override
        public ResourceLocation getSubtypeData(ItemStack stack, UidContext context) {
            return stack.get(AdvancedComponents.CELL_DEFINITION.get());
        }

        @Override
        @SuppressWarnings("deprecation") // Required by JEI 19 for legacy bookmark IDs.
        public String getLegacyStringSubtypeInfo(ItemStack stack, UidContext context) {
            var definitionId = getSubtypeData(stack, context);
            return definitionId == null ? "" : definitionId.toString();
        }
    }
}
