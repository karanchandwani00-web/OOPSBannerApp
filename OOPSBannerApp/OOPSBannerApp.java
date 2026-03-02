/**
 * OOPSBannerApp
 *
 * UC4 - Uses String array and loop to print "OOPS" banner.
 *
 * @author YourName
 * @version 4.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        // Create banner using String array
        String[] banner = {

                String.join("  ",
                        " ***** ",
                        " ***** ",
                        " ******",
                        " ***** "
                ),

                String.join("  ",
                        "*     *",
                        "*     *",
                        "*     *",
                        "*     *"
                ),

                String.join("  ",
                        "*     *",
                        "*     *",
                        "****** ",
                        "*      "
                ),

                String.join("  ",
                        "*     *",
                        "*     *",
                        "*      ",
                        " ***** "
                ),

                String.join("  ",
                        "*     *",
                        "*     *",
                        "*      ",
                        "      *"
                ),

                String.join("  ",
                        "*     *",
                        "*     *",
                        "*      ",
                        "*     *"
                ),

                String.join("  ",
                        " ***** ",
                        " ***** ",
                        "*      ",
                        " ***** "
                )
        };

        // Print using enhanced for-loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}