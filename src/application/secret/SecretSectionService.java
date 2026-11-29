package application.secret;

import java.io.IOException;

import application.ApplicationFacade;
import cli.SecretMenu;

public class SecretSectionService implements SecretSection {
    private final ApplicationFacade application;

    public SecretSectionService(ApplicationFacade application) {
        this.application = application;
    }

    @Override
    public void open() throws IOException {
        application.loadSecretData();
        SecretMenu.run(application.getSecretLogs(), application.getEspecias());
    }
}
