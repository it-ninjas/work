package ch.sbb.tafy;

final class MacTerminalLinkPrinter implements TerminalLinkPrinter {
    @Override
    public void print(String fileUrl, String displayText) {
        System.out.println(fileUrl);
    }
}
