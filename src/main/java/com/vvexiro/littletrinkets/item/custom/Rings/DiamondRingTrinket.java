package com.vvexiro.littletrinkets.item.custom.Rings;

import com.google.common.collect.Multimap;
import dev.emi.trinkets.api.SlotAttributes;
import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.TrinketItem;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class DiamondRingTrinket extends TrinketItem {
    private static final Identifier SHARED_EXTRA_RING_SLOT_ID =
            Identifier.of("littletrinkets", "diamond_ring_extra_slot");

    public DiamondRingTrinket(Settings settings) {
        super(settings);
    }

    @Override
    public Multimap<RegistryEntry<EntityAttribute>, EntityAttributeModifier> getModifiers(
            ItemStack stack, SlotReference slot, LivingEntity entity, Identifier slotIdentifier) {

        var modifiers = super.getModifiers(stack, slot, entity, slotIdentifier);

        SlotAttributes.addSlotModifier(
                modifiers,
                "hand/ring",
                SHARED_EXTRA_RING_SLOT_ID,
                1,
                EntityAttributeModifier.Operation.ADD_VALUE
        );

        return modifiers;
    }
}
