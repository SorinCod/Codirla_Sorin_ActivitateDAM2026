package ro.ase.dam.lab09;

import androidx.annotation.NonNull;

import java.util.Locale;

public class Aparat {

    private String marca;
    private int rezolutieMP;
    private double pret;
    private boolean stabilizare;

    public Aparat() {
    }

    public Aparat(String marca, int rezolutieMP, double pret, boolean stabilizare) {
        this.marca = marca;
        this.rezolutieMP = rezolutieMP;
        this.pret = pret;
        this.stabilizare = stabilizare;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public int getRezolutieMP() { return rezolutieMP; }
    public void setRezolutieMP(int rezolutieMP) { this.rezolutieMP = rezolutieMP; }

    public double getPret() { return pret; }
    public void setPret(double pret) { this.pret = pret; }

    public boolean isStabilizare() { return stabilizare; }
    public void setStabilizare(boolean stabilizare) { this.stabilizare = stabilizare; }

    @NonNull
    @Override
    public String toString() {
        return marca + " | " + rezolutieMP + " MP | "
                + String.format(Locale.getDefault(), "%.2f", pret) + " lei"
                + (stabilizare ? " | cu stabilizare" : " | fără stabilizare");
    }
}