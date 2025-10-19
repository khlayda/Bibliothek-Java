package de.kshghaier.ksabschlussprojekt.testdata;

import de.kshghaier.ksabschlussprojekt.model.*;

import java.util.ArrayList;
import java.util.List;

public class TestDataFactory {
    public static final int AMOUNT_OF_TEST_DATA_OBJECTS=10;

    private static TestDataFactory instance;


    //privat Konstructur
    private TestDataFactory(){}

    public static synchronized TestDataFactory getinstance(){
        if (instance== null){
            instance= new TestDataFactory();
        }
        return instance;}

    public synchronized  List<User> getTestUsers() {
        List<User> Users = new ArrayList<>();

        for (int index = 0; index < AMOUNT_OF_TEST_DATA_OBJECTS; index++) {
            Users.add(new User("Usernummer*" + index, "kSJaFx-*" + index));
            System.out.println();
        }
        return Users;
    }

private synchronized List<BookList> createBlancoTestBookList() {
        List<BookList> booksList = new ArrayList<>();
        for (int i=0 ; i <AMOUNT_OF_TEST_DATA_OBJECTS; i++ ){
            booksList.add(new BookList(BookList.DefaultAusleihenGruppenID+i));
        }
        return booksList;
}

public synchronized List<BookList> createBookList(){
        List<BookList> BooksListnew = this.createBlancoTestBookList();
        for (BookList currentBookList : BooksListnew){
            List<Book> freschcurrentBook = this.createTestBooks();

                    for (Book BookforCurrentBookList : freschcurrentBook){
                        BookforCurrentBookList.setAusleiheGruppenID(currentBookList.getId());

            }
            currentBookList.setBooks(freschcurrentBook);
        }
        return BooksListnew;
}

    public  synchronized List<Book> createTestBooks(){
        List<Book> testBooks= new ArrayList<>();
        for (int index=0; index<AMOUNT_OF_TEST_DATA_OBJECTS;++index){
            Book testBook = new Book();
            testBook.setId(1000+index);
            testBook.setAusleiheGruppenID(2000+index);
            testBook.setBuchTitel("Buch Nummer"+(index+1));
           testBook.setAusleihname("Ausleihnamme Nummer"+(index+1));
           if (index % 2 == 0){
               testBook.setStatus(AusleihStatus.Borrowed);
           }else {
               testBook.setStatus(AusleihStatus.Overdue);
           }
            testBooks.add(testBook);
        }return testBooks;

}}
