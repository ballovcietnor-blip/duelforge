package com.duelforge.bot;

import com.duelforge.profile.BotProfile;
import com.duelforge.profile.Playstyle;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class DuelForgeBot extends PathfinderMob {
    private BotProfile profile;
    private int stunCooldown = 0;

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
        if (this.stunCooldown > 0) {
            this.stunCooldown--;
        }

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

        if (!this.level().isClientSide()) {
            tryStunSlam(target);
            if (this.distanceTo(target) < 4.5f) {
                updateWeaponAndCrit(target);
            }
        }
    }

    private void tryStunSlam(LivingEntity target) {
        boolean canUseTech = this.profile.playstyle() == Playstyle.AGGRESSIVE
            || this.profile.playstyle() == Playstyle.AOY
            || this.profile.playstyle() == Playstyle.ADAPTIVE;

        if (!canUseTech || this.stunCooldown > 0) {
            return;
        }

        double dist = this.distanceTo(target);
        if (this.onGround() && dist >= 4.0 && dist <= 9.0 && this.random.nextDouble() < this.profile.techExecution() * 0.08) {
            this.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.WIND_CHARGE));
            Vec3 current = this.getDeltaMovement();
            this.setDeltaMovement(current.x * 1.15, 0.85, current.z * 1.15);
            this.hurtMarked = true;
            this.stunCooldown = 60;
        } else if (!this.onGround() && this.getDeltaMovement().y < -0.25 && dist <= 4.0) {
            this.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.MACE));
        }
    }

    private void updateWeaponAndCrit(LivingEntity target) {
        boolean targetBlocking = target.isUsingItem() && target.getUseItem().is(Items.SHIELD);
        ItemStack desiredWeapon = targetBlocking
            ? new ItemStack(Items.NETHERITE_AXE)
            : new ItemStack(Items.NETHERITE_SWORD);

        if (!ItemStack.isSameItem(this.getMainHandItem(), desiredWeapon)) {
            this.setItemInHand(InteractionHand.MAIN_HAND, desiredWeapon);
        }

        if (this.onGround() && this.random.nextDouble() < this.profile.critAccuracy() * 0.25) {
            this.jumpFromGround();
        }
    }

    public void setProfile(BotProfile profile) {
        this.profile = profile;
    }

    public BotProfile getProfile() {
        return this.profile;
    }
}
