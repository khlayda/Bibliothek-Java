package de.kshghaier.ksabschlussprojekt.model;

import java.util.ArrayList;
import java.util.List;

public class BookList extends BaseModel{
    public static final int DefaultAusleihenGruppenID =150;
    private  List<Book> books;

    public BookList(){
        this.books= new ArrayList<>();
    }

    public BookList(Integer ID){
        super(ID);
    }

    public BookList(int ID, List<Book> books){
        super(ID);
        this.books=books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public  List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        return "Ausleihen Liste  {" + "Ausleihen ="+ books +" } "+ super.toString();
    }
}
