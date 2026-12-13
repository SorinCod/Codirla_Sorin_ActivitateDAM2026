package ro.ase.dam.lab12;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "aparate")
public class AparatFoto {

    @PrimaryKey(autoGenerate = true)
    public int id;
    public String denumire;
    public int rezolutie;
    public boolean flash;

    public AparatFoto() {
    }

    @Ignore
    public AparatFoto(String denumire, int rezolutie, boolean flash) {
        this.denumire = denumire;
        this.rezolutie = rezolutie;
        this.flash = flash;
    }

    @NonNull
    @Override
    public String toString() {
        return "AparatFoto{" +
                "id=" + id +
                ", denumire='" + denumire + '\'' +
                ", rezolutie=" + rezolutie +
                ", flash=" + flash +
                '}';
    }
}