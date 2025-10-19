module de.kshghaier.ksabschlussprojekt {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens de.kshghaier.ksabschlussprojekt to javafx.fxml;
    exports de.kshghaier.ksabschlussprojekt;
    exports de.kshghaier.ksabschlussprojekt.gui.login;
    opens de.kshghaier.ksabschlussprojekt.gui.login to javafx.fxml;

    exports de.kshghaier.ksabschlussprojekt.gui.dashboard;
    opens de.kshghaier.ksabschlussprojekt.gui.dashboard to javafx.fxml;
}