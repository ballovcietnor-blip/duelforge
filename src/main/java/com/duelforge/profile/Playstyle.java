package com.duelforge.profile;

public enum Playstyle {
    ADAPTIVE(0.75, 0.65, true, false),
    LAZY(0.25, 0.20, false, false),
    AGGRESSIVE(0.95, 0.80, false, false),
    AOY(1.00, 0.85, false, false), // Always On You
    CALM(0.50, 0.45, false, false),
    PLAYER_STYLE(0.70, 0.60, true, true);

    public final double aggression;
    public final double mobility;
    public final boolean adaptive;
    public final boolean mirrorPlayer;

    Playstyle(double aggression, double mobility, boolean adaptive, boolean mirrorPlayer) {
        this.aggression = aggression;
        this.mobility = mobility;
        this.adaptive = adaptive;
        this.mirrorPlayer = mirrorPlayer;
    }
}
