package com.cpsx.sim;

/**
 * The multiplier is arithmetic on a displayed number. Nothing here creates
 * clicks, presses keys or sends packets.
 */
public final class SimulationManager {
    private SimulationManager() {}

    public static boolean isValid(int multiplier) {
        return multiplier >= 1 && multiplier <= 5;
    }

    public static int simulate(int originalCps, int multiplier) {
        return Math.max(0, originalCps) * (isValid(multiplier) ? multiplier : 1);
    }
}
