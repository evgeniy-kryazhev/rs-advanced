package dev.rsadvanced.client.emi;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.stack.Comparison;
import dev.rsadvanced.client.CellViewerItems;
import dev.rsadvanced.content.AdvancedComponents;

@EmiEntrypoint
public final class RSAdvancedEmiPlugin implements EmiPlugin {
    @Override
    public void register(EmiRegistry registry) {
        var comparison = Comparison.compareData(stack -> stack.get(AdvancedComponents.CELL_DEFINITION.get()));
        for (var item : CellViewerItems.all()) {
            registry.setDefaultComparison(item, comparison);
        }
    }
}
