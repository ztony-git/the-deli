package com.pluralsight.util;

public class ColorUtil {
    public static final String RESET = "\033[0m";
    public static final int[] MONEY = {17, 255, 0};
    public static final int[] SANDWICH = {176, 91, 0};
    public static final int[] DRINK = {0, 111, 239};
    public static final int[] CHIPS = {251, 255, 14};
    public static final int[] MEAT = {145, 53, 3};
    public static final int[] CHEESE = {251, 189, 43};
    public static final int[] REGULAR_TOPPING = {0, 156, 27};
    public static final int[] SAUCE = {255, 255, 255};


    private ColorUtil() {}

    public static String setColor(int[] rgb) {
        StringBuilder sb = new StringBuilder();

        sb.append("\033[38;2;").append(rgb[0]).append(';')
                .append(rgb[1]).append(';').append(rgb[2]).append('m');

        return sb.toString();
    }

    public static String coloredString(String string, int[] rgb) {
        StringBuilder sb = new StringBuilder();

        sb.append("\033[38;2;").append(rgb[0]).append(';')
                .append(rgb[1]).append(';').append(rgb[2]).append('m');
        sb.append(string);
        sb.append(RESET);

        return sb.toString();
    }

    public static String gradientString(String string, int[] startColors, int[] endColors) {
        StringBuilder sb = new StringBuilder();

        int length = string.length();

        for(int c = 0; c < length; c++) {
            double t = (double) c / length;

            int r = (int) (startColors[0] * (1 - t) + endColors[0] * t);
            int g = (int) (startColors[1] * (1 - t) + endColors[1] * t);
            int b = (int) (startColors[2] * (1 - t) + endColors[2] * t);

            sb.append("\033[38;2;").append(r).append(';')
                    .append(g).append(';').append(b).append('m');
            sb.append(string.charAt(c));
        }

        sb.append(RESET);

        return sb.toString();
    }
}
