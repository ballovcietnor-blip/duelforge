package com.duelforge.bot;

import com.duelforge.DuelForgeMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class DuelForgeRegistry {
    public static final EntityType<DuelForgeBot> DUEL_BOT = Registry.register(
        BuiltInRegistries.ENTITY_TYPE,
        Identifier.fromNamespaceAndPath(DuelForgeMod.MOD_ID, "duel_bot"),
        EntityType.Builder.of(DuelForgeBot::new, MobCategory.MONSTER)
            .sized(0.6f, 1.8f)
            .build("duel_bot")
    );

    public static void register() {
        FabricDefaultAttributeRegistry.register(
            DUEL_BOT,
            DuelForgeBot.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.28)
                .add(Attributes.ATTACK_DAMAGE, 4.0)
                .add(Attributes.FOLLOW_RANGE, 32.0)
        );
    }
}
