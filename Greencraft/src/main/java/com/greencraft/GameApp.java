package com.greencraft;

import com.greencraft.core.GameFacade;
import com.greencraft.utils.EventLogger;
import javafx.application.Application;
import javafx.scene.*;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.stage.Stage;
public class GameApp extends Application {
    private GameFacade facade;
    public void start(Stage stage) {
        facade = new GameFacade();
        Group root = new Group();
        for (int x = -5; x <= 5; x++) {
            for (int z = -5; z <= 5; z++) {
                Box b = new Box(1, 0.1, 1);
                b.setTranslateX(x);
                b.setTranslateY(3.5);
                b.setTranslateZ(z);
                b.setMaterial(new PhongMaterial(Color.LIGHTGRAY));
                root.getChildren().add(b);
            }
        }
        facade.init(root);
        PerspectiveCamera camera = facade.getCamera();
        Scene scene = new Scene(root, 900, 600, true);
        scene.setFill(Color.SKYBLUE);
        scene.setCamera(camera);
        scene.setOnKeyPressed(event -> {
            KeyCode code = event.getCode();
            switch(code) {
                case DIGIT1 -> facade.createStoneBlockAtPlayer();
                case DIGIT2 -> facade.createGrassBlockAtPlayer();
                case DIGIT3 -> facade.createWaterBlockAtPlayer();
                case G -> facade.deleteBlockAtPlayer();
                case T -> facade.makeNearestBlockGlowing();
                case H -> facade.setWalkMovement();
                case F -> facade.setFlyMovement();
                case J -> facade.setSlideMovement();
                case W, A, S, D, SPACE, CONTROL -> facade.movePlayer(code);
            }
        });
        stage.setTitle("Greencraft 3D - Patterns Demo");
        stage.setScene(scene);
        stage.show();
        EventLogger.log("Game started");
    }
    public static void main(String[] args) { 
        launch(); 
    }
}
