package com.vvexiro.littletrinkets.item.custom.Aglets;

import com.google.common.collect.Multimap;
import dev.emi.trinkets.api.SlotAttributes;
import dev.emi.trinkets.api.SlotReference;
import dev.emi.trinkets.api.TrinketItem;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class DiamondAglet extends TrinketItem {

    private static final Identifier SHARED_EXTRA_AGLET_SLOT_ID =
            Identifier.of("littletrinkets", "diamond_aglet_extra_slot");

    public DiamondAglet(Settings settings) {
        super(settings);
    }

    @Override
    public Multimap<RegistryEntry<EntityAttribute>, EntityAttributeModifier> getModifiers(
            ItemStack stack, SlotReference slot, LivingEntity entity, Identifier slotIdentifier) {

        var modifiers = super.getModifiers(stack, slot, entity, slotIdentifier);

        // Keeps using slotIdentifier so the +20% movement speed DOES stack if two aglets are worn
        modifiers.put(
                EntityAttributes.GENERIC_MOVEMENT_SPEED,
                new EntityAttributeModifier(
                        slotIdentifier,
                        0.2,
                        EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
                )
        );

        // Uses the static ID so the extra slot DOES NOT stack past +1
        SlotAttributes.addSlotModifier(
                modifiers,
                "feet/aglet",
                SHARED_EXTRA_AGLET_SLOT_ID,
                1,
                EntityAttributeModifier.Operation.ADD_VALUE
        );

        return modifiers;
    }
}
