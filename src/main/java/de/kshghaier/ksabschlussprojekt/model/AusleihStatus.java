package de.kshghaier.ksabschlussprojekt.model;

import java.util.ArrayList;
import java.util.List;

public enum AusleihStatus{
    Borrowed ("Ausgeliehen", "Borrowed"),
    Return ("Zurückgeben","Return"),
    Overdue ("Überfällig", "Overdue");

    private final String statusText;
    private final String statusName;

AusleihStatus (String statusTexts, String statusName){
    this.statusText=statusTexts;
    this.statusName=statusName;}

    public String getStatusText() { return statusText;}

    public String getStatusName() { return statusName;}

    public static AusleihStatus fromOrdinal (int ordinal){
    if (ordinal<0 || ordinal>= values().length){
        return Borrowed;
    }
    return values()[ordinal];
    }

    public static List<String> getStausTexts(){
    List<String> statusTexts = new ArrayList<>();

    for (AusleihStatus status:values()){
        statusTexts.add(status.getStatusText());
    }
    return statusTexts;
    }


    public static AusleihStatus fromStatusText (String text){
    for (AusleihStatus status: values()){
        if (status.statusText.equalsIgnoreCase(text)){
            return status;
        }
    }
        return Borrowed;
    }

    public static  AusleihStatus fromStatusName (String name){
    for (AusleihStatus status: values()){
        if (status.statusName.equalsIgnoreCase(name)){
            return status;
        }
    }
    return Borrowed;
    }



}
