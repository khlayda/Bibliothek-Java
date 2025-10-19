package de.kshghaier.ksabschlussprojekt.gui.dashboard;

import de.kshghaier.ksabschlussprojekt.model.Book;
import javafx.scene.control.ListCell;
import javafx.scene.text.Font;

public class AusleiheListViewCell extends ListCell<Book> {
@Override
    public void updateItem (Book bookToShow, boolean empty){

        super.updateItem(bookToShow,empty);

        if (empty || bookToShow == null){
            setText(null);
            setGraphic(null);
        }
        else {
            setText(bookToShow.getBeautifulOutputText());
            setFont(new Font("Console", 18));
        }

    }
}
