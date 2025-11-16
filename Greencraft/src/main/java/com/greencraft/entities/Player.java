package com.greencraft.entities;
import com.greencraft.utils.Observer;
import com.greencraft.entities.movement.MovementStrategy;
import javafx.scene.Node;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
public class Player {
    private Box node;
    private MovementStrategy movement;
    public Player() {
        node = new Box(0.8, 1, 0.8);
        node.setTranslateY(2);
        node.setTranslateZ(0);
        node.setTranslateX(0);
        node.setMaterial(new PhongMaterial(javafx.scene.paint.Color.BLUE));
    }
    public Node getNode() { 
        return node; 
    }
    public void setMovement(MovementStrategy m) {
        this.movement = m;
        Observer.getInstance().publish("Player movement changed to: " + m.getClass().getSimpleName());
    }
    public void update() {
        if(movement != null) {
            movement.move(this);
        }
    }
    public MovementStrategy getMovement() {
        return movement;
    }
    public void jump() {
        node.setTranslateY(node.getTranslateY() - 0.5);
        Observer.getInstance().publish("Player jumped");
    }
    public double getX() { 
        return node.getTranslateX(); 
    }
    public double getY() { 
        return node.getTranslateY(); 
    }
    public double getZ() { 
        return node.getTranslateZ(); 
    }
}
