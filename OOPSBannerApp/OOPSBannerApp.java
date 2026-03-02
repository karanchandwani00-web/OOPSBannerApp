/**
 * OOPSBannerApp
 *
 * UC7 - Encapsulate character banner patterns inside CharacterPattern class.
 * This allows scalable, reusable, and organized pattern management.
 *
 * @author YourName
 * @version 7.0
 */
public class OOPSBannerApp {

    // Inner static class to represent character and its banner pattern
    static class CharacterPattern {
        private final char character;
        private final String[] pattern;

        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String getLine(int row) {
            if (row < 0 || row >= pattern.length) {
                throw new IllegalArgumentException("Row out of range");
            }
            return pattern[row];
        }
    }

    // Static map of character patterns for quick lookup
    private static final CharacterPattern[] patterns = {
        new CharacterPattern('O', new String[] {
            " ***** ",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            "*     *",
            " ***** "
        }),
        new CharacterPattern('P', new String[] {
            "****** ",
            "*     *",
            "*     *",
            "****** ",
            "*      ",
            "*      ",
            "*      "
        }),
        new CharacterPattern('S', new String[] {
            " ***** ",
            "*     *",
            "*      ",
            " ***** ",
            "      *",
            "*     *",
            " ***** "
        }),
    };

    // Retrieve CharacterPattern by character
    private static CharacterPattern getPattern(char c) {
        for (CharacterPattern cp : patterns) {
            if (cp.getCharacter() == c) {
                return cp;
            }
        }
        throw new IllegalArgumentException("Pattern for character " + c + " not found");
    }

    public static void main(String[] args) {
        String word = "OOPS";
        final int ROWS = 7;

        for (int i = 0; i < ROWS; i++) {
            StringBuilder lineBuilder = new StringBuilder();

            for (int j = 0; j < word.length(); j++) {
                CharacterPattern cp = getPattern(word.charAt(j));
                lineBuilder.append(cp.getLine(i));
                if (j < word.length() - 1) {
                    lineBuilder.append("  ");  // spacing between letters
                }
            }
            System.out.println(lineBuilder.toString());
        }
    }
}
