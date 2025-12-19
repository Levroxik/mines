package com.example.minesweeper;

public class Cell {
    private boolean mina;
    private boolean odkryto;
    private boolean vlajka;
    private int pocetMin;

    public Cell() {
        this.mina = false;
        this.odkryto = false;
        this.vlajka = false;
        this.pocetMin = 0;
    }

    public boolean isMina() {
        return mina;
    }

    public void setMina(boolean mina) {
        this.mina = mina;
    }

    public boolean isOdkryto() {
        return odkryto;
    }

    public void setOdkryto(boolean odkryto) {
        this.odkryto = odkryto;
    }

    public boolean isVlajka() {
        return vlajka;
    }

    public void setVlajka(boolean vlajka) {
        this.vlajka = vlajka;
    }

    public int getPocetMin() {
        return pocetMin;
    }

    public void setPocetMin(int pocetMin) {
        this.pocetMin = pocetMin;
    }
}
