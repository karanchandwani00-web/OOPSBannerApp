/**
 * OOPSBannerApp
 *
 * UC8 - Use HashMap for character patterns for efficient lookup and rendering.
 *
 * @author YourName
 * @version 8.0
 */

import java.util.Map;
import java.util.HashMap;

public class OOPSBannerApp {

    // Inner static class to encapsulate banner pattern for a character
    static class CharacterPattern {
        private final String[] pattern;

        public CharacterPattern(String[] pattern) {
            this.pattern = pattern;
        }

        public String getLine(int row) {
            if (row < 0 || row >= pattern.length) {
                throw new IllegalArgumentException("Row out of range");
            }
            return pattern[row];
        }
    }

    // Static map for character to pattern mapping
    private static final Map<Character, CharacterPattern> patternMap = new HashMap<>();

    // Static block to initialize the pattern map
    static {
        patternMap.put('O', new CharacterPattern(new String[] {
            " ***** ",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            " ***** "
        }));

        patternMap.put('P', new CharacterPattern(new String[] {
            "****** ",
            "*     *",
            "*     *",
            "****** ",
            "*      ",
            "*      ",
            "*      "
        }));

        patternMap.put('S', new CharacterPattern(new String[] {
            " ***** ",
            "*     *",
            "*      ",
            " ***** ",
            "      *",
            "*     *",
            " ***** "
        }));
    }

    // Method to render a word banner using the patternMap
    public static void renderBanner(String word) {
        final int ROWS = 7;
        for (int row = 0; row < ROWS; row++) {
            StringBuilder lineBuilder = new StringBuilder();

            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
                CharacterPattern cp = patternMap.get(ch);
                if (cp == null) {
                    throw new IllegalArgumentException("No pattern defined for character: " + ch);
                }
                lineBuilder.append(cp.getLine(row));
                if (i < word.length() - 1) {
                    lineBuilder.append("  "); // space between letters
                }
            }
            System.out.println(lineBuilder.toString());
        }
    }

    public static void main(String[] args) {
        String word = "OOPS";
        renderBanner(word);
    }
}
