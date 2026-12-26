package com.cpsx.tracking;

import java.util.ArrayDeque;

/** Counts clicks in a rolling one-second window. Observes only. */
public class CpsTracker {
    private static final long WINDOW = 1000L;
    private static final int MAX = 1000;
    private final ArrayDeque<Long> clicks = new ArrayDeque<Long>();

    public static long now() { return System.nanoTime() / 1000000L; }

    public void click(long time) {
        prune(time);
        if (clicks.size() < MAX) clicks.addLast(time);
    }

    public int cps(long time) {
        prune(time);
        return clicks.size();
    }

    public void clear() { clicks.clear(); }

    private void prune(long time) {
        while (!clicks.isEmpty() && time - clicks.peekFirst() >= WINDOW) clicks.removeFirst();
    }
}
