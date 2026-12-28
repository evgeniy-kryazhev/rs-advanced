package dev.rsadvanced.test.client;

import com.mojang.blaze3d.platform.NativeImage;
import dev.architectury.platform.Platform;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.stack.EmiStack;
import dev.rsadvanced.client.CellViewerItems;
import dev.rsadvanced.content.AdvancedComponents;
import dev.rsadvanced.feature.disk.CellDefinitions;
import dev.rsadvanced.feature.disk.InfiniteDiskItem;
import dev.rsadvanced.feature.disk.InfiniteStorageBlockItem;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.REIRuntime;
import me.shedaniel.rei.api.client.registry.entry.EntryRegistry;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

import static dev.rsadvanced.test.TestAssertions.assertEquals;

/** Only load the adapter for the viewer installed in this development client. */
abstract class CellViewerClientCheck {
    static final String VIEWER = System.getProperty("rsadvanced.test.recipeViewer", "none");
    static final CellViewerClientCheck INSTANCE = switch (VIEWER) {
        case "jei" -> new JeiCellClientCheck();
        case "emi" -> new Emi();
        case "rei" -> new Rei();
        case "none" -> null;
        default -> throw new IllegalArgumentException("Unknown viewer " + VIEWER);
    };
    static final int INVENTORY_Y = 160;
    static final int VIEWER_Y = 184;

    static void checkViewerInstallation() {
        if (VIEWER.equals("none")) {
            for (String modId : List.of("jei", "emi", "roughlyenoughitems")) {
                if (Platform.isModLoaded(modId)) {
                    throw new AssertionError("Expected a client without recipe viewers, found " + modId);
                }
            }
        }
    }

    abstract boolean ready();

    abstract void search(String text);

    abstract Collection<ItemStack> entries();

    abstract void render(GuiGraphics graphics, List<ItemStack> cells, int startX, int spacing);

    void checkCatalog(Minecraft minecraft) {
        var expected = CellDefinitions.entries(minecraft.getConnection().registryAccess()).stream()
                .map(Map.Entry::getKey).collect(Collectors.toSet());
        var ingredients = entries();
        for (var itemType : List.of(InfiniteDiskItem.class, InfiniteStorageBlockItem.class)) {
            var ids = ingredients.stream()
                    .filter(stack -> itemType.isInstance(stack.getItem()))
                    .map(stack -> stack.get(AdvancedComponents.CELL_DEFINITION.get()))
                    .collect(Collectors.toSet());
            assertEquals(expected, ids);
        }
    }

    void checkBadges(NativeImage pixels, int scale, int startX, int spacing, List<String> labels) {
        // Compare the inside of each 8x8 badge in the same frame so animated fluids match.
        for (int index = 0; index < labels.size(); index++) {
            int x = startX + index * spacing;
            for (int dx = 10; dx < 14; dx++) {
                for (int dy = 10; dy < 14; dy++) {
                    int pixelX = (x + dx) * scale;
                    int reference = pixels.getPixelRGBA(pixelX, (INVENTORY_Y + dy) * scale);
                    int actual = pixels.getPixelRGBA(pixelX, (VIEWER_Y + dy) * scale);
                    if (reference != actual) {
                        throw new AssertionError(VIEWER + " badge differs from inventory for " + labels.get(index));
                    }
                }
            }
        }
    }

    private static final class Emi extends CellViewerClientCheck {
        @Override
        boolean ready() {
            return !EmiApi.getIndexStacks().isEmpty();
        }

        @Override
        void search(String text) {
            EmiApi.setSearchText(text);
        }

        @Override
        Collection<ItemStack> entries() {
            return EmiApi.getIndexStacks().stream()
                    .filter(stack -> CellViewerItems.isCell(stack.getKey()))
                    .map(EmiStack::getItemStack).toList();
        }

        @Override
        void render(GuiGraphics graphics, List<ItemStack> cells, int startX, int spacing) {
            for (int index = 0; index < cells.size(); index++) {
                EmiStack.of(cells.get(index)).render(graphics, startX + index * spacing, VIEWER_Y, 0);
            }
        }
    }

    private static final class Rei extends CellViewerClientCheck {
        @Override
        boolean ready() {
            var runtime = REIRuntime.getInstance();
            return runtime.isOverlayVisible() && runtime.getSearchTextField() != null
                    && !EntryRegistry.getInstance().getPreFilteredList().isEmpty();
        }

        @Override
        void search(String text) {
            REIRuntime.getInstance().getSearchTextField().setText(text);
        }

        @Override
        Collection<ItemStack> entries() {
            return EntryRegistry.getInstance().getPreFilteredList().stream()
                    .map(entry -> entry.getValue())
                    .filter(ItemStack.class::isInstance)
                    .map(ItemStack.class::cast).toList();
        }

        @Override
        void render(GuiGraphics graphics, List<ItemStack> cells, int startX, int spacing) {
            for (int index = 0; index < cells.size(); index++) {
                var bounds = new Rectangle(startX + index * spacing, VIEWER_Y, 16, 16);
                EntryStacks.of(cells.get(index)).render(graphics, bounds, -1, -1, 0);
            }
        }
    }
}
