package com.example.lajki;

public class Zbiur {
    private int Zdjecie;
    private int liczbaPolubien;
    private int Kolor;

    public Zbiur(int zdjecie, int liczbaPolubien , int Kolor) {
        this.Zdjecie = zdjecie;
        this.liczbaPolubien = liczbaPolubien;
        this.Kolor = Kolor;
    }

    public int getZdjecie() {
        return Zdjecie;
    }

    public void setZdjecie(int zdjecie) {
        Zdjecie = zdjecie;
    }

    public int getLiczbaPolubien() {
        return liczbaPolubien;
    }

    public void setLiczbaPolubien(int liczbaPolubien) {
        this.liczbaPolubien = liczbaPolubien;
    }

    public int getKolor() {
        return Kolor;
    }

    public void setKolor(int kolor) {
        Kolor = kolor;
    }
}
