package chloe.horseymod.client.datagen;

import chloe.horseymod.Horseymod2;
import chloe.horseymod.blocks.ModBlocks;
import chloe.horseymod.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagsProvider.ItemTagsProvider {

    public static final TagKey<Item> WILLOW_LOGS = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "willow_logs"));

    public ModItemTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture, null);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(WILLOW_LOGS)
                .add(ModItems.getRK(ModBlocks.WILLOW_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.WILLOW_WOOD.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_WILLOW_LOG.asItem()))
                .add(ModItems.getRK(ModBlocks.STRIPPED_WILLOW_WOOD.asItem()))
                .setReplace(true);

        tag(ItemTags.LOGS_THAT_BURN)
                .addOptionalTag(WILLOW_LOGS);
    }
}
