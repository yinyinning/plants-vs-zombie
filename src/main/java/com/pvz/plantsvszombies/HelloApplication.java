package com.pvz.plantsvszombies;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import static com.pvz.plantsvszombies.config.GameConfig.*;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage){
        int totalWidth=COLS*CELL_WIDTH;
        int totalHeight=ROWS*CELL_HEIGHT;
        Canvas canvas = new Canvas(totalWidth, totalHeight);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        for(int row=0;row<ROWS;row++){
            for(int col=0;col<COLS;col++){
                if((row+col)%2==0){
                    gc.setFill(Color.rgb(80,160,80));
                }
                else {
                    gc.setFill(Color.rgb(120,200,120));
                }
                gc.fillRect(col*CELL_WIDTH,row*CELL_HEIGHT,CELL_WIDTH,CELL_HEIGHT);
            }
        }
        gc.setStroke(Color.rgb(60,120,60));
        gc.setLineWidth(1);
        for (int row=0;row<ROWS;row++){
            gc.strokeLine(0,row*CELL_HEIGHT,totalWidth,row*CELL_HEIGHT);
        }
        for (int col=0;col<COLS;col++){
            gc.strokeLine(col*CELL_WIDTH,0,col*CELL_WIDTH,totalHeight);
        }
        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Plants Vs Zombies");
        stage.setResizable(false);
        stage.show();
    }
}
