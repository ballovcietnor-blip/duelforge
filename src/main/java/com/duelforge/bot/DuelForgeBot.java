package com.duelforge.bot;

import com.duelforge.profile.BotProfile;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.level.Level;

public class DuelForgeBot extends PathfinderMob {
    private BotProfile profile;

    public DuelForgeBot(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    public void setProfile(BotProfile profile) {
        this.profile = profile;
    }

    public BotProfile getProfile() {
        return this.profile;
    }
}
