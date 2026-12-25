package chloe.horseymod;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final SoundEvent DUCK_AMBIENT = registerSoundEvents("duck_ambient");
    public static final SoundEvent DUCK_HURT = registerSoundEvents("duck_hurt");
    public static final SoundEvent DUCK_DEATH = registerSoundEvents("duck_death");

    public static void registerModSounds() {
        Horseymod2.LOGGER.info("Registering Mod Sounds for " + Horseymod2.MOD_ID); }

    private static SoundEvent registerSoundEvents(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }
}
