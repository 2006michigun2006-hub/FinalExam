package com.greencraft.blocks;
import com.greencraft.blocks.visitor.BlockVisitor;
import com.greencraft.utils.Observer; 
import javafx.scene.Node;
public abstract class Block {
    protected BlockType type; 
    protected Node node;
    protected int maxHP = 100; 
    protected int currentHP;
    public Block() {
        //Для каких нибудь других паттернов можно дополнить эту часть кодика, реально не знаю что туда добавить
    }
    public Node getNode() { 
        return node; 
    }
    public BlockType getType() { 
        return type; 
    }
    public abstract void accept(BlockVisitor visitor);
    public int getCurrentHP() {
        return currentHP;
    }
    public boolean isUnbreakable() {
        return maxHP == -1; 
    }
    public boolean takeDamage(int damage) {
        if(isUnbreakable() == true) {
            Observer.getInstance().publish("Block is unbreakeable");
            return false; 
        }
        this.currentHP -= damage;
        Observer.getInstance().publish("The HP is left for breaking Block: " + currentHP + " out of " + maxHP);
        if(this.currentHP == 0) {
            Observer.getInstance().publish("Block after so many attempts is finally destroyed!!!!");
            return true; 
        }       
        return false; 
}