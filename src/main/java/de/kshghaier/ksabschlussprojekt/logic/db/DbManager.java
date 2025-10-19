package de.kshghaier.ksabschlussprojekt.logic.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLNonTransientConnectionException;
import java.util.ArrayList;
import java.util.List;
import de.kshghaier.ksabschlussprojekt.model.*;


    public class DbManager {

        //region 0.Konstanten
        private static final String JDBC_DRIVER = "org.mariadb.jdbc.Driver";

        private static final String DB_LOCAL_SERVER_IP_ADDRESS = "localhost/";
        private static final String DB_LOCAL_NAME              = "bibliotheksverwaltung";

        private static final String DB_LOCAL_CONNECTION_URL =
                "jdbc:mariadb://" + DB_LOCAL_SERVER_IP_ADDRESS + DB_LOCAL_NAME;

        private static final String DB_LOCAL_USER_NAME = "root";
        private static final String DB_LOCAL_USER_PW   = "";


        //endregion

        //region 1. Decl. and Init Attribute
        private static DbManager  instance;
        /**
         * Zugriff auf die Datenbanktablle tblUser
         */
        private        Daobooks daobooks;
        //endregion

        //region 2. Konstruktoren

        /**
         * Standardkonstruktor
         */
        private DbManager() {
            this.daobooks = new Daobooks();
        }

        //endregion

        //region 3. Get Instanze

        /**
         * Gibt einzige Instanz zurück
         *
         * @return instance : DbManager : Einzige Instanz
         */
        public static synchronized DbManager getInstance() {
            if (instance == null) {
                instance = new DbManager();
            }

            return instance;
        }

        //endregion

        //region 4. Database Connection

        /**
         * Gibt eine generierte Datenbankverbindung mit Lese(r) als auch Schreibrechten(w)
         * zurueckt oder null sollte etwas schiefgelaufen sein.
         *
         * @return rwDbConnection : {@link Connection} : Verbindung zur Datenbank mit rw - Rechten
         */
        private Connection getRwDbConnection() throws Exception {
            Connection rwDbConnection = null;

            try {
                //: Registeren des JDBC driver
                Class.forName(JDBC_DRIVER);

                //2. Offenen einer Verbindung
                rwDbConnection = DriverManager.getConnection(DB_LOCAL_CONNECTION_URL, DB_LOCAL_USER_NAME, DB_LOCAL_USER_PW);

            } catch (SQLNonTransientConnectionException sqlNoConnectionEx) {
                throw new Exception("Keine Datenbankverbindung - ist MySql per Xampp gestartet?");
            } catch (ClassNotFoundException classNotFoundEx) {
                throw new Exception("JDBC Treiber konnte nicht geladen werden - org.mariadb.jdbc:mariadb-java-client:3.5.2 als maven- dependency nicht eingebunden");
            }

            return rwDbConnection;
        }


        /**
         * Checkt ob die Datenbank online ist oder nicht,
         * indem die Verbindung ueber {@link DbManager#getRwDbConnection()} geoffenet und direkt
         * wieder mit {@link DbManager#getRwDbConnection().close()} geschlossen wird.
         * Gibt es eine Fehlermeldung wird false zurueckgegeben
         * und die Datenbank ist nicht online dann ist das die {@link SQLNonTransientConnectionException}
         * oder durch den fehlenden JDBC Treiber {@link ClassNotFoundException},
         * hier ist dann die maven-dependency org.mariadb.jdbc:mariadb-java-client:3.5.1 nicht zum
         * Projekt hinzugefuegt worden.
         *
         * @return isOnline : boolean : true : Dbist Online : false nicht
         */
        public boolean isDatabaseOnline() {
            boolean isOnline = true;
            try {
                this.getRwDbConnection().close();
            } catch (Exception e) {
                e.printStackTrace();
                isOnline = false;
            }
            return isOnline;
        }
        //endregion


        //region 5. CRUD -Operationen DaoPackets

        public void insertBookIntoDbTbl(Book BookToInsert) {

            try {
                if (this.isDatabaseOnline()) {
                    this.daobooks.insertDataRecordIntoDbTbl(this.getRwDbConnection(), BookToInsert);
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }

        public void insertBooksIntoDbTbl(List<Book> booksToInsert) {

            try {
                if (this.isDatabaseOnline()) {
                    this.daobooks.insertDataRecordsIntoDbTbl(this.getRwDbConnection(), booksToInsert);
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }

        public List<Book> getAllBooksFromDb() {
            List<Book> allPackets = new ArrayList<>();

            try {
                if (this.isDatabaseOnline()) {
                    allPackets = this.daobooks.getAllDataRecordsFromDbTbl(this.getRwDbConnection());
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }

            return allPackets;
        }


        public Book getBookById(int id) {
            Book specificPacketFromDbById = new Book();

            try {
                if (this.isDatabaseOnline()) {
                    specificPacketFromDbById =
                            this.daobooks.getSpecificDataRecordFromDbTblById(this.getRwDbConnection(), id);
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }

            return specificPacketFromDbById;
        }


        public void deleteBook(Book bookToDelete) {
            try {
                if (this.isDatabaseOnline()) {
                    this.daobooks.deleteDataRecordFromDbTbl(this.getRwDbConnection(), bookToDelete);
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }




        public void updateBook(Book packetToUpdate) {
            try {
                if (this.isDatabaseOnline()) {
                    //Neue Verbindung erstellen
                    this.daobooks.updateDataRecordIntoDbTbl(this.getRwDbConnection(), packetToUpdate);
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        }


        //endregion


    }


