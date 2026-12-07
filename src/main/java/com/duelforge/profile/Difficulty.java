package com.duelforge.profile;

public enum Difficulty {
    EASY(10, 8.0, 0.20, 0.15),
    MEDIUM(7, 5.0, 0.40, 0.35),
    HARD(5, 3.0, 0.60, 0.55),
    PROFESSIONAL(3, 1.8, 0.75, 0.72),
    EXPERT(2, 1.0, 0.88, 0.85),
    INSANE(1, 0.4, 0.96, 0.94),
    PERFECT(0, 0.0, 1.00, 1.00);

    public final int reactionTicks;
    public final double aimJitterDegrees;
    public final double critAccuracy;
    public final double techExecution;

    Difficulty(int reactionTicks, double aimJitterDegrees, double critAccuracy, double techExecution) {
        this.reactionTicks = reactionTicks;
        this.aimJitterDegrees = aimJitterDegrees;
        this.critAccuracy = critAccuracy;
        this.techExecution = techExecution;
    }
}
