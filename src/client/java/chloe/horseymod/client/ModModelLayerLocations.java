package chloe.horseymod.client;

import chloe.horseymod.Horseymod2;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class ModModelLayerLocations {
    public static final ModelLayerLocation WILLOW_BOAT =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "boat/willow_boat"), "main");
    public static final ModelLayerLocation WILLOW_CHEST_BOAT =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(Horseymod2.MOD_ID, "chest_boat/willow_boat"), "main");
}
