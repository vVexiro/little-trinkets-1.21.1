package com.vvexiro.littletrinkets.item;

import com.vvexiro.littletrinkets.LittleTrinkets;
import com.vvexiro.littletrinkets.item.custom.Aglets.CopperAglet;
import com.vvexiro.littletrinkets.item.custom.Aglets.DiamondAglet;
import com.vvexiro.littletrinkets.item.custom.Aglets.GoldenAglet;
import com.vvexiro.littletrinkets.item.custom.Aglets.IronAglet;
import com.vvexiro.littletrinkets.item.custom.HeartAmulets.DiamondHeartAmulet;
import com.vvexiro.littletrinkets.item.custom.HeartAmulets.GoldenHeartAmulet;
import com.vvexiro.littletrinkets.item.custom.HeartAmulets.IronHeartAmulet;
import com.vvexiro.littletrinkets.item.custom.Rings.*;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;


public class ModItems {

    public static final Item DIAMOND_RING = registerItem("diamond_ring", new DiamondRing(new Item.Settings().maxCount(1)));
    public static final Item DIAMOND_EMERALD_RING = registerItem("diamond_emerald_ring", new DiamondEmeraldRing(new Item.Settings().maxCount(1)));
    public static final Item DIAMOND_AMETHYST_RING = registerItem("diamond_amethyst_ring", new DiamondAmethystRing(new Item.Settings().maxCount(1)));
    public static final Item GOLDEN_RING = registerItem("golden_ring", new GoldenRing(new Item.Settings().maxCount(1)));
    public static final Item GOLDEN_AMETHYST_RING = registerItem("golden_amethyst_ring", new GoldenAmethystRing(new Item.Settings().maxCount(1)));
    public static final Item IRON_RING = registerItem("iron_ring", new IronRing(new Item.Settings().maxCount(1)));
    public static final Item IRON_AMETHYST_RING = registerItem("iron_amethyst_ring", new IronAmethystRing(new Item.Settings().maxCount(1)));

    public static final Item DIAMOND_HEART_AMULET = registerItem("diamond_heart_amulet", new DiamondHeartAmulet(new Item.Settings().maxCount(1)));
    public static final Item GOLDEN_HEART_AMULET = registerItem("golden_heart_amulet", new GoldenHeartAmulet(new Item.Settings().maxCount(1)));
    public static final Item IRON_HEART_AMULET = registerItem("iron_heart_amulet", new IronHeartAmulet(new Item.Settings().maxCount(1)));

    public static final Item DIAMONDAGLET = registerItem("diamond_aglet", new DiamondAglet(new Item.Settings().maxCount(1)));
    public static final Item GOLDENAGLET = registerItem("golden_aglet", new GoldenAglet(new Item.Settings().maxCount(1)));
    public static final Item IRONAGLET = registerItem("iron_aglet", new IronAglet(new Item.Settings().maxCount(1)));
    public static final Item COPPERAGLET = registerItem("copper_aglet", new CopperAglet(new Item.Settings().maxCount(1)));



    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(LittleTrinkets.MOD_ID, name), item);
    }

    public static void registerModItems() {

        LittleTrinkets.LOGGER.info("Regitering Mod Items For " + LittleTrinkets.MOD_ID);
    }
}
