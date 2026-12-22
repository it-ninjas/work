package ch.sbb.tafy;

final class Osc8TerminalLinkPrinter implements TerminalLinkPrinter {

    private static final String ESC = "\u001b";
    private static final String BEL = "\u0007";

    @Override
    public void print(String fileUrl, String displayText) {
        printOsc();
        System.out.print("8;;" + fileUrl);
        printSt();
        System.out.print(toSafeTerminalText(displayText));
        printOsc();
        System.out.print("8;;");
        printSt();
        System.out.println();
    }

    private static void printOsc() {
        final String term = System.getenv("TERM");
        if (term != null && (term.startsWith("screen") || term.startsWith("tmux"))) {
            System.out.print(ESC + "Ptmux;" + ESC + ESC + "]");
        } else {
            System.out.print(ESC + "]");
        }
    }

    private static void printSt() {
        final String term = System.getenv("TERM");
        if (term != null && (term.startsWith("screen") || term.startsWith("tmux"))) {
            System.out.print(BEL + ESC + "\\");
        } else {
            System.out.print(BEL);
        }
    }

    private static String toSafeTerminalText(String input) {
        final StringBuilder builder = new StringBuilder(input.length());
        for (int i = 0; i < input.length(); i++) {
            final char c = input.charAt(i);
            if (Character.isISOControl(c)) {
                builder.append('?');
            } else {
                builder.append(c);
            }
        }
        return builder.toString();
    }
}
