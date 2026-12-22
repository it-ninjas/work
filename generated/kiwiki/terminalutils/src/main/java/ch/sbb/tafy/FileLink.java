package ch.sbb.tafy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Prints a terminal hyperlink to a file.
 * mvn -q -DskipTests compile exec:java -Dexec.mainClass=ch.sbb.tafy.FileLink -Dexec.args="cover-ood.png"
 */

public final class FileLink {

    private FileLink() {}

    public static void main(String[] args) {
        final boolean isHelp = args.length == 1 && ("-h".equals(args[0]) || "--help".equals(args[0]));
        if (args.length != 1 || isHelp) {
            printUsage();
            System.exit(isHelp ? 0 : 2);
            return;
        }

        new FileLink().run(args[0]);
    }

    private void run(String fileName) {

        final Path filePath = Path.of(fileName);
        if (!Files.isRegularFile(filePath)) {
            System.err.printf("fileName-link: %s: No such fileName%n", fileName);
            System.exit(1);
            return;
        }

        final Path absolutePath;
        try {
            absolutePath = filePath.toRealPath();
        } catch (IOException e) {
            System.err.printf("fileName-link: %s: %s%n", fileName, e.getMessage());
            System.exit(1);
            return;
        }

        final TerminalLinkPrinter linkPrinter = chooseLinkPrinter();
        final String fileUrl = absolutePath.toUri().toASCIIString();
        final String displayText = fileName;
        linkPrinter.print(fileUrl, displayText);
    }

    private static void printUsage() {
        System.err.println("Usage: java ... ch.sbb.tafy.FileLink <file>");
        System.err.println("Prints a terminal hyperlink to the specified file.");
    }

    private TerminalLinkPrinter chooseLinkPrinter() {
        final String termProgram = System.getenv("TERM_PROGRAM");
        if ("Apple_Terminal".equals(termProgram)) {
            return new MacTerminalLinkPrinter();
        }
        return new Osc8TerminalLinkPrinter();
    }
}
