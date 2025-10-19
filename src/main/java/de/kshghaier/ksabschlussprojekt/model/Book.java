package de.kshghaier.ksabschlussprojekt.model;

public class Book extends BaseModel {

    public static final String DefaultBuchTitel = "DefaultBuch";
    public static final String DEfaultAusleihname = "Unbekannte Person";

    private String BuchTitel;
    private String Ausleihname;
    private AusleihStatus status;
    private Integer AusleiheGruppenID;

    public Book() {
        this.AusleiheGruppenID = DefaultId;
        this.BuchTitel = DefaultBuchTitel;
        this.Ausleihname = DEfaultAusleihname;
        this.status = AusleihStatus.Borrowed;
    }

    public Book(int ID, int ausleiheGruppenID, String BuchTitel, String Ausleihname, AusleihStatus status) {
        super(ID);
        this.AusleiheGruppenID = ausleiheGruppenID;
        this.BuchTitel = BuchTitel;
        this.Ausleihname = Ausleihname;
        this.status = status;
    }

    public Integer getAusleiheGruppenID() {
        return AusleiheGruppenID;}

    public void setAusleiheGruppenID(int ausleiheGruppenID) {
        this.AusleiheGruppenID = ausleiheGruppenID;}

    public String getBuchTitel() {
        return BuchTitel;
    }

    public void setBuchTitel(String buchTitel) {
        this.BuchTitel = buchTitel;
    }

    public String getAusleihname() {
        return Ausleihname;
    }
    public void setAusleihname(String ausleihname) {
        this.Ausleihname = ausleihname;
    }

    public AusleihStatus getStatus() {
        return status;
    }

    public void setStatus(AusleihStatus status) {
        this.status = status;
    }

    public String getBeautifulOutputText() {
        return
                " ID = " + this.getId() + " -> " +
                " AusleiheGruppenID=" + this.AusleiheGruppenID ;
    }
@Override
public String toString() {
    return "Ausleihe {" +
            ", AusleiheGruppenID=" + AusleiheGruppenID +
            "BuchTitel='" + BuchTitel + '\'' +
            ", Ausleihname='" + Ausleihname + '\'' +
            ", status=" + status +
            '}'+ super.toString();
}

    

}
