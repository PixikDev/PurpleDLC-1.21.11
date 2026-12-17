package dev.purpledlc.module;

public enum Category {
    MOVEMENT("Movement"), PLAYER("Player"), RENDER("Render"), HUD("HUD");

    public final String title;
    Category(String title) { this.title = title; }
}
