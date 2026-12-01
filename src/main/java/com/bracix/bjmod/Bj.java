package com.bracix.bjmod;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Bj {
    public static int me = 0, opp = 0, clicks = 0;
    public static final Map<Integer, String> frames = new HashMap<>();
    private static final Random rng = new Random();

    private static int good() { return 15 + rng.nextInt(7); }
    private static int bust() { return 22 + rng.nextInt(7); }
    private static int lower(int than) { return 4 + rng.nextInt(than - 4); }

    public static void deal() {
        if (clicks % 2 == 0) {
            // igrac pobedjuje: on ima 15-21, ja imam preko 21 ili manje od njega
            opp = good();
            me = rng.nextBoolean() ? bust() : lower(opp);
        } else {
            // ja pobedjujem: ja imam 15-21, igrac ima preko 21 ili manje od mene
            me = good();
            opp = rng.nextBoolean() ? bust() : lower(me);
        }
        clicks++;
        frames.clear();
    }

    public static String forFrame(int frameId) {
        if (clicks == 0) return null;
        String v = frames.get(frameId);
        if (v == null && frames.size() < 2) {
            v = frames.isEmpty() ? "Ti: " + me : "Igrac: " + opp;
            frames.put(frameId, v);
        }
        return v;
    }
}
