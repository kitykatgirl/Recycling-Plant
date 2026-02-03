package com.lusia.bismillah_allah_ocali_nas;

public class Produkt {
    private String nazwa;
    private boolean czykupiony;
    private double cena;

    public Produkt(String nazwa, double cena) {
        this.nazwa = nazwa;
        this.czykupiony = false;
        this.cena = cena;
    }

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public boolean isCzykupiony() {
        return czykupiony;
    }

    public void setCzykupiony(boolean czykupiony) {
        this.czykupiony = czykupiony;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    @Override
    public String toString() {
        return "Produkt{" +
                "nazwa='" + nazwa + '\'' +
                ", czykupiony=" + czykupiony +
                ", cena=" + cena +
                '}';
    }
}
