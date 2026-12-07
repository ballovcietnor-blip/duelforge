package com.duelforge.bot;

import com.duelforge.profile.BotProfile;
import com.duelforge.profile.Playstyle;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class DuelForgeBot extends PathfinderMob {
    private BotProfile profile;

    public DuelForgeBot(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.25, false));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 20.0f));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void aiStep() {
        super.aiStep();
        LivingEntity target = this.getTarget();
        if (target == null || this.profile == null) {
            return;
        }

        double speed = switch (this.profile.playstyle()) {
            case AOY -> 1.45;
            case AGGRESSIVE -> 1.35;
            case LAZY -> 0.85;
            case CALM -> 1.05;
            case ADAPTIVE, PLAYER_STYLE -> 1.20;
        };

        this.getLookControl().setLookAt(target, 30.0f, 30.0f);
        this.getNavigation().moveTo(target, speed);
    }

    public void setProfile(BotProfile profile) {
        this.profile = profile;
    }

    public BotProfile getProfile() {
        return this.profile;
    }
}
