package com.duelforge.profile;

public record BotProfile(
    Difficulty difficulty,
    Playstyle playstyle,
    int reactionTicks,
    double aimJitterDegrees,
    double critAccuracy,
    double techExecution,
    double aggression,
    double mobility,
    boolean adaptive,
    boolean mirrorPlayer
) {
    public static BotProfile of(Difficulty difficulty, Playstyle playstyle) {
        return new BotProfile(
            difficulty,
            playstyle,
            difficulty.reactionTicks,
            difficulty.aimJitterDegrees,
            difficulty.critAccuracy,
            difficulty.techExecution,
            playstyle.aggression,
            playstyle.mobility,
            playstyle.adaptive,
            playstyle.mirrorPlayer
        );
    }
}
