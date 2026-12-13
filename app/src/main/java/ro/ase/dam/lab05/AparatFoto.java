package ro.ase.dam.lab05;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import ro.ase.dam.lab04.TipAparat;

public class AparatFoto implements Parcelable, Serializable {

    private String marca;
    private int rezolutieMP;
    private boolean stabilizare;
    private TipAparat tip;
    private Date dataExpirareGarantie;

    public AparatFoto(String marca, int rezolutieMP, boolean stabilizare, TipAparat tip, Date dataExpirareGarantie) {
        this.marca = marca;
        this.rezolutieMP = rezolutieMP;
        this.stabilizare = stabilizare;
        this.tip = tip;
        this.dataExpirareGarantie = dataExpirareGarantie;
    }

    protected AparatFoto(Parcel in) {
        marca = in.readString();
        rezolutieMP = in.readInt();
        stabilizare = in.readByte() != 0;
        tip = TipAparat.valueOf(in.readString());
        dataExpirareGarantie = new Date(in.readLong());
    }

    public static final Creator<AparatFoto> CREATOR = new Creator<AparatFoto>() {
        @Override
        public AparatFoto createFromParcel(Parcel in) {
            return new AparatFoto(in);
        }

        @Override
        public AparatFoto[] newArray(int size) {
            return new AparatFoto[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(marca);
        dest.writeInt(rezolutieMP);
        dest.writeByte((byte) (stabilizare ? 1 : 0));
        dest.writeString(tip.name());
        dest.writeLong(dataExpirareGarantie.getTime());
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getRezolutieMP() { return rezolutieMP; }
    public void setRezolutieMP(int rezolutieMP) { this.rezolutieMP = rezolutieMP; }

    public boolean isStabilizare() { return stabilizare; }
    public void setStabilizare(boolean stabilizare) { this.stabilizare = stabilizare; }

    public TipAparat getTip() { return tip; }
    public void setTip(TipAparat tip) { this.tip = tip; }

    public Date getDataExpirareGarantie() { return dataExpirareGarantie; }
    public void setDataExpirareGarantie(Date dataExpirareGarantie) { this.dataExpirareGarantie = dataExpirareGarantie; }

    @NonNull
    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());
        return "AparatFoto{" +
                "marca='" + marca + '\'' +
                ", rezolutieMP=" + rezolutieMP +
                ", stabilizare=" + stabilizare +
                ", tip=" + tip +
                ", dataExpirareGarantie=" + sdf.format(dataExpirareGarantie) +
                '}';
    }
}