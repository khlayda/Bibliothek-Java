package de.kshghaier.ksabschlussprojekt.gui.dashboard;

import de.kshghaier.ksabschlussprojekt.model.Book;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.util.Callback;

public class AusleiheCellFactory implements Callback<ListView<Book>, ListCell<Book>> {
    @Override
    public ListCell<Book> call (ListView<Book> param){
        return new AusleiheListViewCell();
    }
}
