package app.db3.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cloths")
public class ClothEntity {
    @Id
    private int clothid;
    private String clothname;
    public ClothEntity(){};

    public ClothEntity(int clothid, String clothname) {
        this.clothid = clothid;
        this.clothname = clothname;
    }

    public int getClothid() {
        return clothid;
    }

    public void setClothid(int clothid) {
        this.clothid = clothid;
    }

    public String getClothname() {
        return clothname;
    }

    public void setClothname(String clothname) {
        this.clothname = clothname;
    }

    @Override
    public String toString() {
        return "ClothEntity{" +
                "clothid=" + clothid +
                ", clothname='" + clothname + '\'' +
                '}';
    }
}
