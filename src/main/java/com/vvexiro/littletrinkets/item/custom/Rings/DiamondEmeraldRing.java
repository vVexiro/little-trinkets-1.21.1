package com.vvexiro.littletrinkets.item.custom.Rings;

import dev.emi.trinkets.api.SlotReference;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;

import net.minecraft.util.Identifier;

public class DiamondEmeraldRing extends DiamondRingTrinket {
    public DiamondEmeraldRing(Settings settings) {
        super(settings);
    }

    @Override
    public void tick(ItemStack stack, SlotReference slot, LivingEntity entity) {
        if (!entity.getWorld().isClient() && entity.age % 20 == 0) {
            entity.addStatusEffect(new StatusEffectInstance(StatusEffects.HERO_OF_THE_VILLAGE, 40, 3, true, false));
        }
    }
}
