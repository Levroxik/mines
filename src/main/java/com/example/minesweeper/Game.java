package com.example.minesweeper;

import java.util.Random;

public class Game {
    private Cell[][] pole;
    private int radky;
    private int sloupce;
    private int pocetMin;
    private boolean prohral;

    public Game(int radky, int sloupce, int pocetMin) {
        this.radky = radky;
        this.sloupce = sloupce;
        this.pocetMin = pocetMin;
        this.prohral = false;

        pole = new Cell[radky][sloupce];

        // inicializace pole
        for (int i = 0; i < radky; i++) {
            for (int j = 0; j < sloupce; j++) {
                pole[i][j] = new Cell();
            }
        }

        umistiMiny();
        vypocitejCisla();
    }

    private void umistiMiny() {
        Random random = new Random();
        int umisteno = 0;

        while (umisteno < pocetMin) {
            int r = random.nextInt(radky);
            int c = random.nextInt(sloupce);

            if (!pole[r][c].isMina()) {
                pole[r][c].setMina(true);
                umisteno++;
            }
        }
    }

    private void vypocitejCisla() {
        for (int i = 0; i < radky; i++) {
            for (int j = 0; j < sloupce; j++) {
                if (!pole[i][j].isMina()) {
                    int pocet = 0;

                    for (int di = -1; di <= 1; di++) {
                        for (int dj = -1; dj <= 1; dj++) {
                            int ni = i + di;
                            int nj = j + dj;

                            if (ni >= 0 && ni < radky && nj >= 0 && nj < sloupce) {
                                if (pole[ni][nj].isMina()) {
                                    pocet++;
                                }
                            }
                        }
                    }

                    pole[i][j].setPocetMin(pocet);
                }
            }
        }
    }

    public void odkryj(int r, int c) {
        if (prohral || r < 0 || r >= radky || c < 0 || c >= sloupce) {
            return;
        }

        if (pole[r][c].isOdkryto() || pole[r][c].isVlajka()) {
            return;
        }

        pole[r][c].setOdkryto(true);

        if (pole[r][c].isMina()) {
            prohral = true;
            return;
        }

        if (pole[r][c].getPocetMin() == 0) {
            for (int di = -1; di <= 1; di++) {
                for (int dj = -1; dj <= 1; dj++) {
                    odkryj(r + di, c + dj);
                }
            }
        }
    }

    public void prepniVlajku(int r, int c) {
        if (prohral || pole[r][c].isOdkryto()) {
            return;
        }

        pole[r][c].setVlajka(!pole[r][c].isVlajka());
    }

    public Cell getCell(int r, int c) {
        return pole[r][c];
    }

    public int getRadky() {
        return radky;
    }

    public int getSloupce() {
        return sloupce;
    }

    public boolean isProhral() {
        return prohral;
    }
}
