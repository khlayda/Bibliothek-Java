package de.kshghaier.ksabschlussprojekt.gui;

import de.kshghaier.ksabschlussprojekt.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class GuiController {
    private Stage mainStage;
    private static GuiController instance;
    private static final String LOGINLAYOUTFXML = "login-layout.fxml";
    private static final String BOOKDASHBOARDLAYOUT = "book-dashboard-layout.fxml";

    private GuiController(){}

    public static synchronized GuiController getInstance(){
        if (instance==null){
            instance = new GuiController();
        }
        return instance;
    }

    public void setMainStage(Stage mainStage) {
        this.mainStage = mainStage;
    }

    public Stage getMainStage() {
        return mainStage;
    }

    public void openLogin(){
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource(LOGINLAYOUTFXML));
            Scene scene = new Scene(fxmlLoader.load(), 400, 400);
            this.openGui(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void openPacketDashboard(){
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource(BOOKDASHBOARDLAYOUT));
            Scene scene= new Scene(fxmlLoader.load(),700,550);
            this.openGui(scene);
        }catch (Exception e) {
            e.printStackTrace();
        }}

    private void openGui(Scene scene) {
        this.mainStage.setTitle("KSAbschlussprojekt");
        this.mainStage.setScene(scene);
        this.mainStage.show();
    }
}
