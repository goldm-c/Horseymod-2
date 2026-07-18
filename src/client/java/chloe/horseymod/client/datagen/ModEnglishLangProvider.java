package chloe.horseymod.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModEnglishLangProvider extends FabricLanguageProvider {
    public ModEnglishLangProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        // Specifying en_us is optional, as it's the default language code
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider holderLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add("block.horseymod-2.aged_bricks", "Aged Bricks");
        translationBuilder.add("block.horseymod-2.aged_brick_slab", "Aged Brick Slab");
        translationBuilder.add("block.horseymod-2.aged_brick_stairs", "Aged Brick Stairs");
        translationBuilder.add("block.horseymod-2.aged_brick_wall", "Aged Brick Wall");
        translationBuilder.add("block.horseymod-2.willow_log", "Willow Log");
        translationBuilder.add("block.horseymod-2.willow_planks", "Willow Planks");
        translationBuilder.add("block.horseymod-2.willow_slab", "Willow Slab");
        translationBuilder.add("block.horseymod-2.willow_stairs", "Willow Stairs");
    }
}
