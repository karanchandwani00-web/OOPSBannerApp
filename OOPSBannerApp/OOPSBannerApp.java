/**
 * OOPSBannerApp
 *
 * UC6 - Modular banner generation using static helper methods for O, P, S.
 *
 * @author YourName
 * @version 6.0
 */
public class OOPSBannerApp {

    // Static method to get letter O's banner line for a given row
    private static String getO(int row) {
        String[] o = {
            " ***** ",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            " ***** "
        };
        return o[row];
    }

    // Static method to get letter P's banner line for a given row
    private static String getP(int row) {
        String[] p = {
            "****** ",
            "*     *",
            "*     *",
            "****** ",
            "*      ",
            "*      ",
            "*      "
        };
        return p[row];
    }

    // Static method to get letter S's banner line for a given row
    private static String getS(int row) {
        String[] s = {
            " ***** ",
            "*     *",
            "*      ",
            " ***** ",
            "      *",
            "*     *",
            " ***** "
        };
        return s[row];
    }

    public static void main(String[] args) {

        final int ROWS = 7;
        for (int i = 0; i < ROWS; i++) {
            // For each row, join the letters with two spaces between
            String line = String.join("  ",
                    getO(i),
                    getO(i),
                    getP(i),
                    getS(i)
            );
            System.out.println(line);
        }
    }
}
