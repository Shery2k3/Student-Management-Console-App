package com.example.month1.console;

import java.util.List;


public class ConsoleUI {

    // All color/style constants are now empty strings (no ANSI)
    public static final String RESET   = "";
    public static final String BOLD    = "";
    public static final String DIM     = "";

    public static final String CYAN    = "";
    public static final String GREEN   = "";
    public static final String YELLOW  = "";
    public static final String RED     = "";
    public static final String MAGENTA = "";
    public static final String BLUE    = "";
    public static final String WHITE   = "";

    // Box-drawing characters — plain ASCII
    private static final String TL = "+", TR = "+", BL = "+", BR = "+";
    private static final String H = "-", V = "|";
    private static final String LT = "+", RT = "+", TT = "+", BT = "+", CROSS = "+";

    // ── Printing helpers ─────────────────────────────────────────

    public static void print(String text) {
        System.out.print(text);
    }

    public static void println(String text) {
        System.out.println(text);
    }

    public static void println() {
        System.out.println();
    }

    // ── Styled messages ──────────────────────────────────────────

    public static void success(String msg) {
        println("  [OK] " + msg);
    }

    public static void error(String msg) {
        println("  [ERROR] " + msg);
    }

    public static void warn(String msg) {
        println("  [WARN] " + msg);
    }

    public static void info(String msg) {
        println("  [INFO] " + msg);
    }

    public static void prompt(String msg) {
        print("  > " + msg);
    }

    // ── Banner / Header ──────────────────────────────────────────

    public static void printBanner(String title) {
        int width = 56;
        String line = repeat(H, width);
        println();
        println("  " + TL + line + TR);
        String padded = centerPad(title, width);
        println("  " + V + padded + V);
        println("  " + BL + line + BR);
    }

    public static void printSectionHeader(String title) {
        println();
        println("  === " + title + " ===");
    }

    public static void printSubHeader(String title) {
        println();
        println("  -- " + title + " --");
    }

    // ── Menu ─────────────────────────────────────────────────────

    public static void printMenu(String title, String[][] items) {
        printSectionHeader(title);
        println();
        for (String[] item : items) {
            String key = item[0];
            String label = item[1];
            println("    [" + key + "] " + label);
        }
        println();
        prompt("Select an option: ");
    }

    // ── Table Builder ────────────────────────────────────────────

    /**
     * Print a nicely formatted table.
     *
     * @param headers column headers
     * @param rows    list of row data (each String[] same length as headers)
     */
    public static void printTable(String[] headers, List<String[]> rows) {
        if (headers == null || headers.length == 0) return;

        int cols = headers.length;
        int[] widths = new int[cols];

        // Measure column widths
        for (int i = 0; i < cols; i++) {
            widths[i] = stripAnsi(headers[i]).length();
        }
        for (String[] row : rows) {
            for (int i = 0; i < cols && i < row.length; i++) {
                widths[i] = Math.max(widths[i], stripAnsi(row[i]).length());
            }
        }

        // Add padding
        for (int i = 0; i < cols; i++) {
            widths[i] += 2;
        }

        String indent = "    ";

        // Top border
        println(indent + TL + topBorder(widths) + TR);

        // Header row
        StringBuilder headerRow = new StringBuilder(indent + V);
        for (int i = 0; i < cols; i++) {
            headerRow.append(padCell(headers[i], widths[i])).append(V);
        }
        println(headerRow.toString());

        // Header separator
        println(indent + LT + midBorder(widths) + RT);

        // Data rows
        if (rows.isEmpty()) {
            int totalWidth = 0;
            for (int w : widths) totalWidth += w + 1;
            totalWidth -= 1;
            String emptyMsg = centerPad("No data found", totalWidth);
            println(indent + V + emptyMsg + V);
        } else {
            for (String[] row : rows) {
                StringBuilder rowStr = new StringBuilder(indent + V);
                for (int i = 0; i < cols; i++) {
                    String val = (i < row.length) ? row[i] : "";
                    rowStr.append(padCell(val, widths[i])).append(V);
                }
                println(rowStr.toString());
            }
        }

        // Bottom border
        println(indent + BL + bottomBorder(widths) + BR);
    }

    // ── Detail Card ──────────────────────────────────────────────

    /**
     * Print a single-record detail card (key-value pairs).
     */
    public static void printDetailCard(String title, String[][] fields) {
        int maxKeyLen = 0;
        for (String[] f : fields) {
            maxKeyLen = Math.max(maxKeyLen, f[0].length());
        }
        printSubHeader(title);
        for (String[] f : fields) {
            String key = f[0];
            String val = f[1];
            println("    " + padRight(key, maxKeyLen) + " : " + val);
        }
    }

    // ── Stat Box (Dashboard) ─────────────────────────────────────

    /**
     * Print a row of stat boxes for the dashboard.
     *
     * @param stats array of {label, value, color}
     */
    public static void printStatBoxes(String[][] stats) {
        int boxWidth = 22;
        String line = repeat(H, boxWidth);

        StringBuilder top = new StringBuilder("    ");
        StringBuilder mid = new StringBuilder("    ");
        StringBuilder lbl = new StringBuilder("    ");
        StringBuilder bot = new StringBuilder("    ");

        for (String[] stat : stats) {
            String label = stat[0];
            String value = stat[1];

            top.append(TL).append(line).append(TR).append("  ");
            mid.append(V).append(centerPad(value, boxWidth)).append(V).append("  ");
            lbl.append(V).append(centerPad(label, boxWidth)).append(V).append("  ");
            bot.append(BL).append(line).append(BR).append("  ");
        }

        println(top.toString());
        println(mid.toString());
        println(lbl.toString());
        println(bot.toString());
    }

    // ── String utilities ─────────────────────────────────────────

    public static String repeat(String s, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) sb.append(s);
        return sb.toString();
    }

    public static String padRight(String s, int width) {
        int visibleLen = stripAnsi(s).length();
        int padding = width - visibleLen;
        if (padding <= 0) return s;
        return s + " ".repeat(padding);
    }

    public static String padCell(String s, int width) {
        int visibleLen = stripAnsi(s).length();
        int padding = width - visibleLen;
        if (padding <= 0) return " " + s + " ";
        int left = padding / 2;
        int right = padding - left;
        return " ".repeat(left) + s + " ".repeat(right);
    }

    public static String centerPad(String s, int width) {
        int visibleLen = stripAnsi(s).length();
        int padding = width - visibleLen;
        if (padding <= 0) return s;
        int left = padding / 2;
        int right = padding - left;
        return " ".repeat(left) + s + " ".repeat(right);
    }

    public static String stripAnsi(String s) {
        return s.replaceAll("\u001B\\[[;\\d]*m", "");
    }

    // ── Table border helpers ─────────────────────────────────────

    private static String topBorder(int[] widths) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < widths.length; i++) {
            if (i > 0) sb.append(TT);
            sb.append(repeat(H, widths[i]));
        }
        return sb.toString();
    }

    private static String midBorder(int[] widths) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < widths.length; i++) {
            if (i > 0) sb.append(CROSS);
            sb.append(repeat(H, widths[i]));
        }
        return sb.toString();
    }

    private static String bottomBorder(int[] widths) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < widths.length; i++) {
            if (i > 0) sb.append(BT);
            sb.append(repeat(H, widths[i]));
        }
        return sb.toString();
    }
}
