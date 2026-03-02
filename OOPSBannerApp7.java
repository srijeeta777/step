public class OOPSBannerApp7 {

    static class CharacterPatternMap {
        char ch;
        String[] pattern;

        CharacterPatternMap(char ch, String[] pattern) {
            this.ch = ch;
            this.pattern = pattern;
        }
    }

    public static CharacterPatternMap[] createMaps() {
        return new CharacterPatternMap[]{
            new CharacterPatternMap('O', new String[]{
                " ***** ",
                "**   **",
                "**   **",
                "**   **",
                "**   **",
                "**   **",
                " ***** "
            }),
            new CharacterPatternMap('P', new String[]{
                "****** ",
                "**   **",
                "**   **",
                "****** ",
                "**     ",
                "**     ",
                "**     "
            }),
            new CharacterPatternMap('S', new String[]{
                " ***** ",
                "**     ",
                "**     ",
                " ****  ",
                "     **",
                "     **",
                " ***** "
            })
        };
    }

    public static String[] getPattern(char ch, CharacterPatternMap[] maps) {
        for (CharacterPatternMap m : maps) {
            if (m.ch == ch) return m.pattern;
        }
        return new String[]{"       ","       ","       ","       ","       ","       ","       "};
    }

    public static void main(String[] args) {
        CharacterPatternMap[] maps = createMaps();
        String msg = "OOPS";

        for (int row = 0; row < 7; row++) {
            for (char c : msg.toCharArray()) {
                System.out.print(getPattern(c, maps)[row] + "  ");
            }
            System.out.println();
        }
    }
}