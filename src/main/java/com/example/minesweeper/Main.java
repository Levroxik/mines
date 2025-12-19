package com.example.minesweeper;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Main extends Application {

    private Game hra;
    private Button[][] tlacitka;
    private GridPane grid;

    private static final int RADKY = 10;
    private static final int SLOUPCE = 10;
    private static final int MINY = 15;

    @Override
    public void start(Stage stage) {
        hra = new Game(RADKY, SLOUPCE, MINY);

        BorderPane root = new BorderPane();

        Button novaHra = new Button("Nova hra");
        novaHra.setOnAction(e -> restartHry());
        root.setTop(novaHra);

        grid = new GridPane();
        tlacitka = new Button[RADKY][SLOUPCE];

        vytvorHerniPlochu();

        root.setCenter(grid);

        Scene scene = new Scene(root, 350, 380);
        stage.setTitle("Minesweeper");
        stage.setScene(scene);
        stage.show();
    }

    private void vytvorHerniPlochu() {
        for (int i = 0; i < RADKY; i++) {
            for (int j = 0; j < SLOUPCE; j++) {
                Button btn = new Button();
                btn.setPrefSize(35, 35);

                final int radek = i;
                final int sloupec = j;

                btn.setOnMouseClicked(event -> {
                    if (event.getButton() == MouseButton.PRIMARY) {
                        hra.odkryj(radek, sloupec);
                        aktualizujPlochu();
                    } else if (event.getButton() == MouseButton.SECONDARY) {
                        hra.prepniVlajku(radek, sloupec);
                        aktualizujPlochu();
                    }
                });

                tlacitka[i][j] = btn;
                grid.add(btn, j, i);
            }
        }
    }

    private void aktualizujPlochu() {
        for (int i = 0; i < RADKY; i++) {
            for (int j = 0; j < SLOUPCE; j++) {
                Cell bunka = hra.getCell(i, j);
                Button btn = tlacitka[i][j];

                if (bunka.isOdkryto()) {
                    if (bunka.isMina()) {
                        btn.setText("*");
                        btn.setStyle("-fx-background-color: #ff6666;");
                    } else {
                        int pocet = bunka.getPocetMin();
                        btn.setText(pocet > 0 ? String.valueOf(pocet) : "");
                        btn.setStyle("-fx-background-color: #cccccc;");
                    }
                    btn.setDisable(true);
                } else if (bunka.isVlajka()) {
                    btn.setText("F");
                } else {
                    btn.setText("");
                }
            }
        }

        if (hra.isProhral()) {
            zobrazVsechnyMiny();
        }
    }

    private void zobrazVsechnyMiny() {
        for (int i = 0; i < RADKY; i++) {
            for (int j = 0; j < SLOUPCE; j++) {
                if (hra.getCell(i, j).isMina()) {
                    tlacitka[i][j].setText("*");
                    tlacitka[i][j].setStyle("-fx-background-color: #ffcc99;");
                }
            }
        }
    }

    private void restartHry() {
        hra = new Game(RADKY, SLOUPCE, MINY);

        for (int i = 0; i < RADKY; i++) {
            for (int j = 0; j < SLOUPCE; j++) {
                tlacitka[i][j].setText("");
                tlacitka[i][j].setStyle("");
                tlacitka[i][j].setDisable(false);
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}