package com.greencraft.blocks.blockFactory;
import com.greencraft.blocks.Block;
import com.greencraft.utils.Observer;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
public class GrassFactory implements BlockFactory{
    public Block createBlock(){
        Box box = new Box(1, 1, 1);
        box.setTranslateY(2);
        box.setMaterial(new PhongMaterial(Color.GREEN));
        Block b = new SimpleBlock(box, BlockType.GRASS); 
        Observer.getInstance().publish("Created GRASS Block");
        return b;
    }
}