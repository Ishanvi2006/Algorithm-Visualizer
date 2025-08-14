package com.first;

import java.awt.Color;

public class ThemeManager {
    // Default colors for light theme
    private static Color backgroundColor = new Color(240, 248, 255); // Light background
    private static Color barColor = new Color(100, 149, 237); // Default bar color (Cornflower Blue)
    private static Color fontColor = Color.BLACK; // Default text color (Black)

    // Getter methods for the colors
    public static Color getBackgroundColor() {
        return backgroundColor;
    }

    public static Color getBarColor() {
        return barColor;
    }

    public static Color getFontColor() {
        return fontColor;
    }

    // Setter methods to allow changing the theme dynamically
    public static void setBackgroundColor(Color color) {
        backgroundColor = color;
    }

    public static void setBarColor(Color color) {
        barColor = color;
    }

    public static void setFontColor(Color color) {
        fontColor = color;
    }

    // Method to switch between light and dark themes
    public static void applyLightTheme() {
        setBackgroundColor(new Color(240, 248, 255));  // Light background
        setBarColor(new Color(100, 149, 237));  // Light blue bar color
        setFontColor(Color.BLACK);  // Black font
    }

    public static void applyDarkTheme() {
        setBackgroundColor(new Color(45, 45, 48));  // Dark background
        setBarColor(new Color(85, 85, 255));  // Lighter blue for bars
        setFontColor(Color.WHITE);  // White font
    }
}
