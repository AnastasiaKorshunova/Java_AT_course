package com.korshunova.triangle.model;

/**
 * Type of a triangle by its largest angle.
 */
public enum TriangleType {
    RIGHT("right-angled"),
    ACUTE("acute-angled"),
    OBTUSE("obtuse-angled");

    private final String displayName;

    TriangleType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
