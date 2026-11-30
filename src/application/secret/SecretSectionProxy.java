package application.secret;

import java.io.IOException;

import util.Reader;

public class SecretSectionProxy implements SecretSection {
    private static final String ACCESS_WORD = "FR1NG";

    private final SecretSection realSection;
    private final Reader scan = new Reader();

    public SecretSectionProxy(SecretSection realSection) {
        this.realSection = realSection;
    }

    @Override
    public void open() throws IOException {
        boolean secondValidation = validateWord();

        if (!secondValidation) {
            System.out.print("\tAcceso denegado. La palabra de acceso no coincide.\n");
            return;
        }

        realSection.open();
    }

    private boolean validateWord() {
        System.out.print("\tValidación 2 de 2: Ingrese la palabra de acceso: ");
        return ACCESS_WORD.equals(scan.readString().strip());
    }
}
