package de.kshghaier.ksabschlussprojekt.gui.login;

import de.kshghaier.ksabschlussprojekt.gui.GuiController;
import de.kshghaier.ksabschlussprojekt.model.User;
import de.kshghaier.ksabschlussprojekt.testdata.TestDataFactory;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.List;

public class LoginController {
    @FXML
    private TextField userName;
    @FXML
    private PasswordField password;
@FXML
    private void login(){
    String User= userName.getText();
    String Password= password.getText();

    User TestUser= TestDataFactory.getinstance().getTestUsers().get(0);

    if (!TestUser.getUserName().equals(User) || !TestUser.getPasswort().equals(Password)){
        showWrongLoginDataDialog();
    }else {
GuiController.getInstance().openPacketDashboard();
    }

}

    private void showWrongLoginDataDialog() {
        Alert alert=new Alert(Alert.AlertType.ERROR);
alert.setTitle("Fehler");
alert.setHeaderText("Fehlem beim Login");
alert.setContentText("Benutzername oder Passwort sind falsch");
alert.showAndWait();
    }
}
