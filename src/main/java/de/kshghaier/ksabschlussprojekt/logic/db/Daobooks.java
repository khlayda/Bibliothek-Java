package de.kshghaier.ksabschlussprojekt.logic.db;
import de.kshghaier.ksabschlussprojekt.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Daobooks extends Dao{
    private static final String TABLE_NAME = "books";

    private static final String COLUMN_AusleihGruppen_ID = "AusleihGruppenID";
    private static final String COLUMN_BuchTitel   = "BuchTitel";
    private static final String COLUMN_Ausleihname   = "Ausleihname";
    private static final String COLUMN_STATUS   = "status";
    public Daobooks(){
        super(TABLE_NAME);
    }
    @Override
    public void insertDataRecordIntoDbTbl(Connection dbRwConnection, BaseModel baseModelToInsertIntoDbTable ){
        if (baseModelToInsertIntoDbTable instanceof Book bookToInsert ){
            Statement insertStatementToExecute= null;
            try {
                insertStatementToExecute= dbRwConnection.createStatement();
                String insertStatmentText= "INSERT INTO " + TABLE_NAME + " (" +
                        COLUMN_AusleihGruppen_ID + ", " +
                        COLUMN_BuchTitel + ", " +
                        COLUMN_Ausleihname + ", " +
                        COLUMN_STATUS + ") VALUES ('" +
                        bookToInsert.getAusleiheGruppenID() + "', '" +
                        bookToInsert.getBuchTitel() + "', '" +
                        bookToInsert.getAusleihname() + "', '" +
                        bookToInsert.getStatus() + "');";
                System.out.println(">>>>>>>> " + insertStatmentText);
                insertStatementToExecute.executeUpdate(insertStatmentText);
            } catch (Exception e ){
                e.printStackTrace();
            } finally {
                if (insertStatementToExecute != null){
                    try {
                        insertStatementToExecute.close();
                    } catch (SQLException sqlEx) {
                        sqlEx.printStackTrace();
                    }
                }

                 if (dbRwConnection!= null){
                     try {
                    dbRwConnection.close();
                	} catch (SQLException sqlEx) {
                sqlEx.printStackTrace();
            }
                }
            }
        }
    }
    @Override
    public void insertDataRecordsIntoDbTbl (Connection dbRwConnection, List<? extends BaseModel> baseModelsToInsertIntoDbTable){
        Statement insertStatementToExecute = null;
        try {
            for (BaseModel baseModelToInsertIntoTable : baseModelsToInsertIntoDbTable){
                if (baseModelToInsertIntoTable instanceof Book bookToInsert){
                    insertStatementToExecute = dbRwConnection.createStatement();

                    String insertStatementText = "INSERT INTO " + TABLE_NAME + " (" +
                            COLUMN_AusleihGruppen_ID + ", " +
                            COLUMN_BuchTitel + ", " +
                            COLUMN_Ausleihname + ", " +
                            COLUMN_STATUS + ") VALUES ('" +
                            bookToInsert.getAusleiheGruppenID() + "', '" +
                            bookToInsert.getBuchTitel() + "', '" +
                            bookToInsert.getAusleihname() + "', '" +
                            bookToInsert.getStatus() + "');";
                    System.out.println(">>>>>>>> " +insertStatementText);
                    insertStatementToExecute.executeUpdate(insertStatementText);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if (insertStatementToExecute!= null){
                try {
                    insertStatementToExecute.close();
                }catch (SQLException sqlEx){
                    sqlEx.printStackTrace();
                }
            }
            if (dbRwConnection != null){
                try {
                  dbRwConnection.close();
                } catch (SQLException sqlEx) {
                    sqlEx.printStackTrace();
                }
            }
        }
    }
public void updateDataRecordIntoDbTbl (Connection dbRwConnection, BaseModel baseModelToUpdateInDbTable){
        if (baseModelToUpdateInDbTable instanceof Book bookToUpdate){
            Statement updateStatementToExecute = null;
            try {
                updateStatementToExecute= dbRwConnection.createStatement();
                String updateStatementText="UPDATE " + tableName + " SET " +
                        COLUMN_STATUS + " = '" + bookToUpdate.getStatus() + "' WHERE " +
                        COLUMN_ID + " = " + bookToUpdate.getId() + ";";
                System.out.println(">>>>>>>> " +updateStatementText);

                updateStatementToExecute.executeUpdate(updateStatementText);
            } catch (Exception e) {
                e.printStackTrace();
            }finally {
                if (updateStatementToExecute!= null){
                    try {
                        updateStatementToExecute.close();
                    }catch (SQLException sqlEx){
                        sqlEx.printStackTrace();
                    }
                }
                if (dbRwConnection != null){
                    try {
                        dbRwConnection.close();
                    } catch (SQLException sqlEx) {
                        sqlEx.printStackTrace();
                    }
                }
            }}}

        @Override
    public  List<Book> getAllDataRecordsFromDbTbl(Connection dbRwConnection){
List<Book> booksFromDb = new ArrayList<>();
Statement dbStatementToExecute = null;
try {
    dbStatementToExecute=dbRwConnection.createStatement();
    String  getAllDataRecordsStatementText= "SELECT * FROM "+ tableName + ";";

    ResultSet resultSetFromExecuteQuery= dbStatementToExecute.executeQuery(getAllDataRecordsStatementText);
    while (resultSetFromExecuteQuery.next()){

        Book bookFromDbTable = this.getModelFromResultSet(resultSetFromExecuteQuery);
        booksFromDb.add(bookFromDbTable);
    } } catch (Exception e) {
    e.printStackTrace();
}               finally{
                 if (dbStatementToExecute!= null){
                 try {
                    dbStatementToExecute.close();
                 }catch (SQLException sqlEx){
                    sqlEx.printStackTrace();
                 }
            }
            if (dbRwConnection != null){
                try {
                    dbRwConnection.close();
                } catch (SQLException sqlEx) {
                    sqlEx.printStackTrace();
                }
            }
        }
            return booksFromDb;
        }
@Override
    protected Book getModelFromResultSet (ResultSet currentResultSet) throws Exception{
        final int columnIndexId= currentResultSet.findColumn(COLUMN_ID);
        final int columnIndexAusleihGruppenID= currentResultSet.findColumn(COLUMN_AusleihGruppen_ID);
        final int columnIndexBuchTitel = currentResultSet.findColumn(COLUMN_BuchTitel);
        final int columnIndexAusleiName = currentResultSet.findColumn(COLUMN_Ausleihname);
    final int columnIndexStatus = currentResultSet.findColumn(COLUMN_STATUS);

    int id = currentResultSet.getInt(columnIndexId);
    int AusleihenGuppenID = currentResultSet.getInt(columnIndexAusleihGruppenID);
    String Buchtitel = currentResultSet.getString(columnIndexBuchTitel);
    String AusleiName= currentResultSet.getString(columnIndexAusleiName);
    String status = currentResultSet.getString(columnIndexStatus);

    return new Book(id,AusleihenGuppenID,Buchtitel,AusleiName,AusleihStatus.fromStatusText(status));
}
@Override
    public Book getSpecificDataRecordFromDbTblById(Connection dbRwConnection, int iId){
return new Book();
    }
    @Override
    public void deleteDataRecordFromDbTbl(Connection dbRwConnection, BaseModel baseModelToDeleteFromDbTable) {
        if (baseModelToDeleteFromDbTable instanceof Book bookToDelete) {
            Statement deleteStatementToExecute = null;

            try {
                deleteStatementToExecute = dbRwConnection.createStatement();
                String deleteStatementText = "DELETE FROM " + tableName + " WHERE " +
                        COLUMN_ID + " = " + bookToDelete.getId() + ";";
                System.out.println(">>>>>>>> " + deleteStatementText);

                deleteStatementToExecute.executeUpdate(deleteStatementText);
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (deleteStatementToExecute != null) {
                    try {
                        deleteStatementToExecute.close();
                    } catch (SQLException sqlEx) {
                        sqlEx.printStackTrace();
                    }
                }
                if (dbRwConnection != null) {
                    try {
                        dbRwConnection.close();
                    } catch (SQLException sqlEx) {
                        sqlEx.printStackTrace();
                    }
                }
            }
        }
    }

    }








