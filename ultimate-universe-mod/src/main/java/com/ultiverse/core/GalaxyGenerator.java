package com.ultiverse.core;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Deterministic, seed-based first-pass generator. The same seed always gives the same system. */
public final class GalaxyGenerator {
    private static final String[] PREFIXES = {"Astra", "Vela", "Orion", "Nyx", "Kepler", "Eos", "Cygnus", "Lumen", "Aether", "Sol"};
    private static final String[] SUFFIXES = {"Reach", "Prime", "Haven", "Drift", "Crown", "-7", "-19", "Major", "Minor", "Deep"};
    private static final CelestialType[] PLANET_TYPES = CelestialType.values();
    private static final StarClass[] STAR_CLASSES = StarClass.values();

    private GalaxyGenerator() { }

    public static StarSystem generate(long seed) {
        Random random = new Random(seed);
        String name = PREFIXES[random.nextInt(PREFIXES.length)] + " " + SUFFIXES[random.nextInt(SUFFIXES.length)];
        StarClass star = STAR_CLASSES[random.nextInt(7)];
        int starCount = 1 + random.nextInt(3);
        int count = 3 + random.nextInt(8);
        List<CelestialBody> bodies = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            CelestialType type = PLANET_TYPES[random.nextInt(PLANET_TYPES.length)];
            double radius = round(0.25 + random.nextDouble() * (type == CelestialType.GAS_GIANT ? 12.0 : 2.8));
            double gravity = round(0.08 + random.nextDouble() * (type == CelestialType.GAS_GIANT ? 3.8 : 2.2));
            double temperature = Math.round(-220 + random.nextDouble() * 650);
            boolean atmosphere = type != CelestialType.ASTEROID_BELT && random.nextDouble() > 0.22;
            boolean rings = random.nextDouble() < (type == CelestialType.GAS_GIANT ? 0.75 : 0.12);
            bodies.add(new CelestialBody(name + " " + roman(i + 1), type, radius, gravity, temperature, atmosphere, rings));
        }
        return new StarSystem(name, seed, star, starCount, bodies);
    }

    private static double round(double value) { return Math.round(value * 100.0) / 100.0; }

    private static String roman(int number) {
        return switch (number) {
            case 1 -> "I"; case 2 -> "II"; case 3 -> "III"; case 4 -> "IV";
            case 5 -> "V"; case 6 -> "VI"; case 7 -> "VII"; case 8 -> "VIII";
            case 9 -> "IX"; case 10 -> "X"; default -> Integer.toString(number);
        };
    }
}
