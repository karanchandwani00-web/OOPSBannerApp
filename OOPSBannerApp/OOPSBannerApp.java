/**
 * OOPSBannerApp
 *
 * UC5 - Combined array declaration and initialization
 * using String.join() for concise banner creation.
 *
 * @author YourName
 * @version 5.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        String[] banner = {
                String.join("  ", " ***** ", " ***** ", " ******", " ***** "),
                String.join("  ", "*     *", "*     *", "*     *", "*     *"),
                String.join("  ", "*     *", "*     *", "****** ", "*      "),
                String.join("  ", "*     *", "*     *", "*      ", " ***** "),
                String.join("  ", "*     *", "*     *", "*      ", "      *"),
                String.join("  ", "*     *", "*     *", "*      ", "*     *"),
                String.join("  ", " ***** ", " ***** ", "*      ", " ***** ")
        };

        for (String line : banner) {
            System.out.println(line);
        }
    }
}