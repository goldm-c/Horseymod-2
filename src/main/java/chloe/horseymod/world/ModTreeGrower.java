package chloe.horseymod.world;

import chloe.horseymod.Horseymod2;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class ModTreeGrower {
    public static final TreeGrower WILLOW = new TreeGrower(Horseymod2.MOD_ID + "willow",
            Optional.empty(), Optional.of(ModConfiguredFeatures.WILLOW_TREE), Optional.empty());

}
