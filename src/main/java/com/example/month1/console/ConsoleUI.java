package com.example.month1.console;

import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.AnsiConsole;

import java.util.List;

import static org.fusesource.jansi.Ansi.ansi;


public class ConsoleUI {

    // ── Color shortcuts ──────────────────────────────────────────
    public static final String RESET   = ansi().reset().toString();
    public static final String BOLD    = ansi().bold().toString();
    public static final String DIM     = ansi().a(Ansi.Attribute.INTENSITY_FAINT).toString();

    public static final String CYAN    = ansi().fgBrightCyan().toString();
    public static final String GREEN   = ansi().fgBrightGreen().toString();
    public static final String YELLOW  = ansi().fgBrightYellow().toString();
    public static final String RED     = ansi().fgBrightRed().toString();
    public static final String MAGENTA = ansi().fgBrightMagenta().toString();
    public static final String BLUE    = ansi().fgBrightBlue().toString();
    public static final String WHITE   = ansi().fgBrightDefault().toString();

    // Box-drawing characters (single line)
    private static final String TL = "┌", TR = "┐", BL = "└", BR = "┘";
    private static final String H = "─", V = "│";
    private static final String LT = "├", RT = "┤", TT = "┬", BT = "┴", CROSS = "┼";

    static {
        AnsiConsole.systemInstall();
    }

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
        println(GREEN + "  ✔ " + msg + RESET);
    }

    public static void error(String msg) {
        println(RED + "  ✘ " + msg + RESET);
    }

    public static void warn(String msg) {
        println(YELLOW + "  ⚠ " + msg + RESET);
    }

    public static void info(String msg) {
        println(CYAN + "  ℹ " + msg + RESET);
    }

    public static void prompt(String msg) {
        print(YELLOW + "  ▸ " + msg + RESET);
    }

    // ── Banner / Header ──────────────────────────────────────────

    public static void printBanner(String title) {
        int width = 56;
        String line = repeat(H, width);
        println();
        println(CYAN + BOLD + "  " + TL + line + TR + RESET);
        String padded = centerPad(title, width);
        println(CYAN + BOLD + "  " + V + padded + V + RESET);
        println(CYAN + BOLD + "  " + BL + line + BR + RESET);
    }

    public static void printSectionHeader(String title) {
        println();
        println(MAGENTA + BOLD + "  ╔══ " + title + " ══╗" + RESET);
    }

    public static void printSubHeader(String title) {
        println();
        println(BLUE + BOLD + "  ── " + title + " ──" + RESET);
    }

    // ── Menu ─────────────────────────────────────────────────────

    public static void printMenu(String title, String[][] items) {
        printSectionHeader(title);
        println();
        for (String[] item : items) {
            String key = item[0];
            String label = item[1];
            if ("0".equals(key)) {
                println(DIM + "    [" + RED + key + DIM + "] " + RED + label + RESET);
            } else {
                println(DIM + "    [" + CYAN + key + DIM + "] " + WHITE + label + RESET);
            }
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
        println(DIM + indent + TL + topBorder(widths) + TR + RESET);

        // Header row
        StringBuilder headerRow = new StringBuilder(DIM + indent + V + RESET);
        for (int i = 0; i < cols; i++) {
            headerRow.append(BOLD + CYAN + padCell(headers[i], widths[i]) + RESET + DIM + V + RESET);
        }
        println(headerRow.toString());

        // Header separator
        println(DIM + indent + LT + midBorder(widths) + RT + RESET);

        // Data rows
        if (rows.isEmpty()) {
            int totalWidth = 0;
            for (int w : widths) totalWidth += w + 1;
            totalWidth -= 1;
            String emptyMsg = centerPad("No data found", totalWidth);
            println(DIM + indent + V + RESET + DIM + emptyMsg + DIM + V + RESET);
        } else {
            for (String[] row : rows) {
                StringBuilder rowStr = new StringBuilder(DIM + indent + V + RESET);
                for (int i = 0; i < cols; i++) {
                    String val = (i < row.length) ? row[i] : "";
                    rowStr.append(padCell(val, widths[i]) + DIM + V + RESET);
                }
                println(rowStr.toString());
            }
        }

        // Bottom border
        println(DIM + indent + BL + bottomBorder(widths) + BR + RESET);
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
            println(DIM + "    " + CYAN + padRight(key, maxKeyLen) + DIM + " : " + WHITE + val + RESET);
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

        // Top borders
        StringBuilder top = new StringBuilder("    ");
        StringBuilder mid = new StringBuilder("    ");
        StringBuilder lbl = new StringBuilder("    ");
        StringBuilder bot = new StringBuilder("    ");

        for (String[] stat : stats) {
            String label = stat[0];
            String value = stat[1];
            String color = stat[2];

            top.append(color).append(TL).append(line).append(TR).append(RESET).append("  ");
            mid.append(color).append(V).append(BOLD).append(centerPad(value, boxWidth)).append(RESET).append(color).append(V).append(RESET).append("  ");
            lbl.append(color).append(V).append(DIM).append(centerPad(label, boxWidth)).append(RESET).append(color).append(V).append(RESET).append("  ");
            bot.append(color).append(BL).append(line).append(BR).append(RESET).append("  ");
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
