package de.kshghaier.ksabschlussprojekt.logic.db;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.List;
import de.kshghaier.ksabschlussprojekt.model.*;

public abstract class Dao {

    //region 0. Konstanten
    /**
     * Primaerschluessel aller Tabellen dieses Projekts
     * ansonsten koennnte man auch hier PRIMARY KEY als Namen
     * verwenden.
     */
    protected static final String COLUMN_ID = "id";


    //endregion

    //region 1. Decl. and Init Attribute
    protected String tableName;
    //endregion

    //region 2. Konstruktor

    protected Dao(String tableName) {
        this.tableName = tableName;
    }

    //endregion


    //region Insert

    /**
     * Fuegt einen einzelen Datensatz in die Datebanktabelle ein
     *
     * @param dbRwConnection            : {@link Connection} : Db-Connection mit Schreib und Lesezugriff
     * @param baseModelToInsertIntoDbTable : {@link BaseModel : Model welches eingefuegt werden soll
     */
    public abstract void insertDataRecordIntoDbTbl(Connection dbRwConnection, BaseModel baseModelToInsertIntoDbTable);

    /**
     * Fuegt eine Liste von Datensaetzen in die Datebanktabelle ein
     *
     * @param dbRwConnection             : {@link Connection} : Db-Connection mit Schreib und Lesezugriff
     * @param baseModelsToInsertIntoDbTable : {@link BaseModel} : Models welches eingefuegt werden soll
     */
    public abstract void insertDataRecordsIntoDbTbl(Connection dbRwConnection, List<? extends BaseModel> baseModelsToInsertIntoDbTable);
    //endregion

    //region Update

    /**
     * Aendert einen einzelen Datensatz in der Datebanktabelle
     *
     * @param dbRwConnection          : {@link Connection} : Db-Connection mit Schreib und Lesezugriff
     * @param baseModelToUpdateInDbTable : {@link BaseModel} : Model welches geaendert werden soll
     */
    public abstract void updateDataRecordIntoDbTbl(Connection dbRwConnection, BaseModel baseModelToUpdateInDbTable);
    //endregion


    //region Read

    /**
     * Gibt alle Datensaetze eine Datenbanktabelle als {@link List} zurueck
     *
     * @param dbRwConnection : {@link Connection} : Db-Connection mit Schreib und Lesezugriff
     *
     * @return allDataRecordsFromDbTbl : {@link List} Objects extended from {@link BaseModel} : Liste aller Datensaetze
     */
    public abstract List<? extends BaseModel> getAllDataRecordsFromDbTbl(Connection dbRwConnection);

    /**
     * Gibt einen bestimmten Datensatz einer Datenbanktabelle zurueck
     *
     * @param dbRwConnection : {@link Connection} : Db-Connection mit Schreib und Lesezugriff
     * @param iId
     *
     * @return specificDataRecordFoundById : {@link BaseModel}  oder abgeleitet davon: Gesuchtes Objekt oder null,
     * sollte es dieses nicht geben
     */
    public abstract BaseModel getSpecificDataRecordFromDbTblById(Connection dbRwConnection, int iId);
    //endregion

    public abstract void deleteDataRecordFromDbTbl(Connection dbRwConnection, BaseModel baseModelToDeleteFromDbTable);

    //region Delete

//	/**
//	 * Loescht einen bestimmten Datensatz aus der Datenbanktabelle
//	 *
//	 * @param dbRwConnection : {@link Connection} : Db-Connection mit Schreib und Lesezugriff
//	 * @param iId            : int : Id des Objektes welches in der DbTabelle geloscht werden soll
//	 */
//	public abstract void deleteDataRecordInDbTblById(Connection dbRwConnection, int iId);
    //endregion

    //region Model aus ResultSet Formen

    /**
     * Nimmt die Ergebnismenge und formt ein konkretes Model daraus
     *
     * @param currentResultSet : {@link ResultSet} : Ergebnismenge der aktuellen Abfrage
     *
     * @return trip : {@link Object} : Model abgeleitet von der Basisklasse
     *
     * @throws Exception
     */
    protected abstract Object getModelFromResultSet(ResultSet currentResultSet) throws Exception;
    //endregion
}
