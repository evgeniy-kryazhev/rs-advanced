package dev.rsadvanced.client;

import dev.rsadvanced.content.AdvancedContent;
import dev.rsadvanced.feature.disk.InfiniteDiskItem;
import dev.rsadvanced.feature.disk.InfiniteStorageBlockContent;
import dev.rsadvanced.feature.disk.InfiniteStorageBlockItem;
import java.util.List;
import net.minecraft.world.item.Item;

public final class CellViewerItems {
    private CellViewerItems() {
    }

    public static List<Item> all() {
        return List.of(AdvancedContent.ITEM_DISK.get(), AdvancedContent.FLUID_DISK.get(),
                InfiniteStorageBlockContent.ITEM.get(), InfiniteStorageBlockContent.FLUID.get());
    }

    public static boolean isCell(Object item) {
        return item instanceof InfiniteDiskItem || item instanceof InfiniteStorageBlockItem;
    }
}
