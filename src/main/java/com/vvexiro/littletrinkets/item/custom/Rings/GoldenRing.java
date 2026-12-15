package com.vvexiro.littletrinkets.item.custom.Rings;

import com.google.common.collect.Multimap;
import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.TrinketItem;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class GoldenRing extends TrinketItem {
    public GoldenRing(Settings settings) {
        super(settings);
    }

    @Override
    public Multimap<RegistryEntry<EntityAttribute>, EntityAttributeModifier> getModifiers(
            ItemStack stack, SlotReference slot, LivingEntity entity, Identifier slotIdentifier) {

        var modifiers = super.getModifiers(stack, slot, entity, slotIdentifier);

        modifiers.put(
                EntityAttributes.GENERIC_ARMOR,
                new EntityAttributeModifier(
                        slotIdentifier,
                        3.0,
                        EntityAttributeModifier.Operation.ADD_VALUE
                )
        );

        return modifiers;
    }
}
