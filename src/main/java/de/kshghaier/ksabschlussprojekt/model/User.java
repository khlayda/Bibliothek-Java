package de.kshghaier.ksabschlussprojekt.model;

public class User extends BaseModel {

    private static final String DEFAULTUSERNAME= "> No Username <";
    private static final String DEFAULTPASSWORT= "> No Passwort <";

    private String userName;
    private String Passwort;

    public User(){
        this.userName= DEFAULTUSERNAME;
        this.Passwort=DEFAULTPASSWORT;
    }

    public User(String userName, String  passwort){
        this.userName=userName;
        this.Passwort=passwort;
    }

    public User(Integer id, String userName, String passwort){
        super(id);
        this.userName=userName;
        this.Passwort=passwort;
    }

    public String getUserName() {
        return userName;
    }

    public String getPasswort() {
        return Passwort;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPasswort(String passwort) {
        this.Passwort = passwort;
    }

    @Override
    public String toString() {
        return "User{" +
                "userName='" + userName + '\'' +
                ", Passwort='" + Passwort + '\'' +
                "} " + super.toString();

    }
}
