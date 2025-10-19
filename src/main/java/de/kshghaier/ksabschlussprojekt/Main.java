package de.kshghaier.ksabschlussprojekt;

import de.kshghaier.ksabschlussprojekt.gui.GuiController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage mainStage) throws IOException {
        GuiController.getInstance().setMainStage(mainStage);

        GuiController.getInstance().openLogin();
    }

    public static void main(String[] args) {
        launch();
    }
}