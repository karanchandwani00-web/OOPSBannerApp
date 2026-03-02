/**
 * OOPSBannerApp
 *
 * UC3 - Displays "OOPS" banner using String.join()
 * without using '+' operator.
 *
 * @author YourName
 * @version 3.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        // Row 1
        System.out.println(String.join("  ",
                " ***** ",   // O
                " ***** ",   // O
                " ******",   // P
                " ***** "    // S
        ));

        // Row 2
        System.out.println(String.join("  ",
                "*     *",
                "*     *",
                "*     *",
                "*     *"
        ));

        // Row 3
        System.out.println(String.join("  ",
                "*     *",
                "*     *",
                "****** ",
                "*      "
        ));

        // Row 4
        System.out.println(String.join("  ",
                "*     *",
                "*     *",
                "*      ",
                " ***** "
        ));

        // Row 5
        System.out.println(String.join("  ",
                "*     *",
                "*     *",
                "*      ",
                "      *"
        ));

        // Row 6
        System.out.println(String.join("  ",
                "*     *",
                "*     *",
                "*      ",
                "*     *"
        ));

        // Row 7
        System.out.println(String.join("  ",
                " ***** ",
                " ***** ",
                "*      ",
                " ***** "
        ));
    }
}