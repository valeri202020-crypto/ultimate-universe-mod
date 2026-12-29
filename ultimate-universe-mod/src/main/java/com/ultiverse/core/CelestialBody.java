package com.ultiverse.core;

public record CelestialBody(String name, CelestialType type, double radiusEarths,
                            double gravityEarths, double temperatureCelsius,
                            boolean hasAtmosphere, boolean hasRings) { }
