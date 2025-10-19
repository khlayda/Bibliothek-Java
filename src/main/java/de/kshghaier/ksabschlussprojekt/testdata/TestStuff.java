package de.kshghaier.ksabschlussprojekt.testdata;

import de.kshghaier.ksabschlussprojekt.logic.db.DbManager;
import de.kshghaier.ksabschlussprojekt.model.User;
import de.kshghaier.ksabschlussprojekt.model.BookList;

import java.util.ArrayList;
import java.util.List;

public class TestStuff {
    public static void main(String[] args){
        List<User> TestUser = new ArrayList<>();
      TestUser=  TestDataFactory.getinstance().getTestUsers();
      for (User Test:TestUser){
          System.out.println(Test);
      }
      DbManager.getInstance().insertBooksIntoDbTbl(TestDataFactory.getinstance().createBookList().get(2).getBooks());



    }

}
