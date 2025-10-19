package de.kshghaier.ksabschlussprojekt.gui.dashboard;

import de.kshghaier.ksabschlussprojekt.logic.db.DbManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import java.io.IOException;
import javafx.scene.control.*;
import de.kshghaier.ksabschlussprojekt.model.AusleihStatus;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import de.kshghaier.ksabschlussprojekt.model.Book;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class BookDashboardController implements Initializable {

    @FXML
    private TextField id;
    @FXML
    private TextField AusleiheGruppenID;
    @FXML
    private TextField Buchtitel;
    @FXML
    private TextField Ausleihname;
    @FXML
    private ComboBox <AusleihStatus> statusComboBox;
    @FXML
    private ListView<Book> books;
    private AusleiheCellFactory BookCellFactory;
    private Book currentBookselected;

    @Override
    public void initialize (URL location, ResourceBundle ressources ){
        updateListViewBooks();
        initBookStatus();
        statusComboBox.setDisable(false);
        id.setEditable(false);


    }

    private void updateListViewBooks() {
        this.BookCellFactory = new AusleiheCellFactory();
        this.books.setCellFactory(this.BookCellFactory);
        this.books.getItems().clear();
        this.books.setItems(
                FXCollections.observableArrayList(DbManager.getInstance().getAllBooksFromDb()
                )
        );
        this.books.getSelectionModel().selectedItemProperty().addListener(this.getSelectionListener());
    }

    private ChangeListener<Book> getSelectionListener() {
        return (observable, oldBook, currentBook)->{
            if (currentBook!= null){
                this.currentBookselected=currentBook;
                this.setInputSelection();
            }
        };
    }
    private void setInputSelection() {
        this.statusComboBox.setDisable(false);
        this.showCurrentSelectedBookDetails();
    }

    private void showCurrentSelectedBookDetails() {
        this.id.setText(this.currentBookselected.getId().toString());
        this.AusleiheGruppenID.setText(this.currentBookselected.getAusleiheGruppenID().toString());
        this.Buchtitel.setText(this.currentBookselected.getBuchTitel().toString());
        this.Ausleihname.setText(this.currentBookselected.getAusleihname().toString());
        this.statusComboBox.setValue(this.currentBookselected.getStatus());

    }

    private void initBookStatus() {
        this.statusComboBox.setItems(
                FXCollections.observableArrayList(
                        AusleihStatus.values()));
        this.statusComboBox.setDisable(true);
    }
    @FXML
    public void submit(){
        if (currentBookselected==null) {
            showSelectBookDialog();
        }else{
            this.currentBookselected.setStatus(this.statusComboBox.getValue());
            DbManager.getInstance().updateBook(this.currentBookselected);
            resetBookInputSelection();
        }
    }
    public void insertBook(){
        String AusleiheID = AusleiheGruppenID.getText();
        String title = Buchtitel.getText();
        String Name = Ausleihname.getText();
        AusleihStatus status = statusComboBox.getValue();

        if (AusleiheID.isEmpty() || title.isEmpty() || Name.isEmpty() || status == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Fehlende Daten");
            alert.setHeaderText(null);
            alert.setContentText("Bitte füllen Sie alle Felder aus.");
            alert.show();
            return;
        }
            Book book = new Book();
        book.setAusleiheGruppenID(Integer.parseInt(AusleiheID));
        book.setBuchTitel(title);
        book.setAusleihname(Name);
        book.setStatus(status);
        DbManager.getInstance().insertBookIntoDbTbl(book);
        AusleiheGruppenID.clear();
        Buchtitel.clear();
        Ausleihname.clear();
        statusComboBox.setValue(null);
        statusComboBox.setDisable(false);

    }




    private void resetBookInputSelection() {
    this.currentBookselected= null;
    this.updateListViewBooks();
    this.id.clear();
    this.AusleiheGruppenID.clear();
    this.Buchtitel.clear();
    this.Ausleihname.clear();
    this.statusComboBox.setValue(null);
    this.statusComboBox.setDisable(false);
    }
    @FXML
    public void deleteSelectedBook(){
        if (currentBookselected==null) {
            showSelectBookDialog();
        }else{
            Alert alert=new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Löschen bestätigen");
            alert.setHeaderText("Buch löschen ");
            alert.setContentText("Möchten Sie das ausgewählte Buch wirklich löschen?");
            alert.showAndWait().ifPresent(response->{
                if (response== ButtonType.OK){
                    DbManager.getInstance().deleteBook(currentBookselected);
                    resetBookInputSelection();
                }
            });

    }}



    private void showSelectBookDialog() {
        Alert alert=new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Fehler");
        alert.setHeaderText("Ausleihe selektieren ");
        alert.setContentText("Bitte wählen zuerst eine Ausleihe");
        alert.showAndWait();
    }
    @FXML
    private void Abbrechen() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/de/kshghaier/ksabschlussprojekt/login-layout.fxml"));
            Scene loginScene = new Scene(loader.load());
            Stage stage = (Stage) books.getScene().getWindow();
            stage.setScene(loginScene);
            stage.setTitle("Login");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
