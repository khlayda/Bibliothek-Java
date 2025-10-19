package de.kshghaier.ksabschlussprojekt.model;

public abstract class  BaseModel {
    protected static final int DefaultId= -1;
    private Integer id ;

    public BaseModel(){this.id=DefaultId;}

    public BaseModel(Integer id ){this.id=id;}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id){
        this.id=id;
    }

    @Override
    public String toString() {
        return "BaseModel{" +
                "id=" + id +
                '}';
    }
}
