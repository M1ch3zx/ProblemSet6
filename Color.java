package edu.monmouth.campusvehicle;

public enum Color {

    RED,
    BLACK,
    GREEN,
    BLUE,
    WHITE,
    YELLOW,
    UNKNOWN;

    @Override
    public String toString() {
        return name();
    }
}
