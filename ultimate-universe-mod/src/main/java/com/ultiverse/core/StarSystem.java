package com.ultiverse.core;

import java.util.List;

public record StarSystem(String name, long seed, StarClass primaryStar,
                          int starCount, List<CelestialBody> bodies) {
    public StarSystem {
        bodies = List.copyOf(bodies);
    }
}
