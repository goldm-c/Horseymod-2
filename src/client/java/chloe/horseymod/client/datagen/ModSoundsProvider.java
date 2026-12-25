package chloe.horseymod.client.datagen;

import chloe.horseymod.Horseymod2;
import chloe.horseymod.ModSounds;
import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

import java.util.concurrent.CompletableFuture;

public class ModSoundsProvider extends FabricSoundsProvider {
    public ModSoundsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider provider, SoundExporter soundExporter) {
        soundExporter.add(ModSounds.DUCK_AMBIENT, SoundTypeBuilder.of(ModSounds.DUCK_AMBIENT).subtitle("sounds.horseymod-2.duck_ambient")
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "duck_quack_1")))
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "duck_quack_2")))
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "duck_quack_3"))));
        soundExporter.add(ModSounds.DUCK_HURT, SoundTypeBuilder.of(ModSounds.DUCK_HURT).subtitle("sounds.horseymod-2.duck_hurt")
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "duck_hurt_1"))));
        soundExporter.add(ModSounds.DUCK_DEATH, SoundTypeBuilder.of(ModSounds.DUCK_DEATH).subtitle("sounds.horseymod-2.duck_death")
                .sound(SoundTypeBuilder.RegistrationBuilder.ofFile(Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "duck_death_1"))));
    }

    @Override
    public String getName() {
        return "Horseymod Sounds";
    }
}
