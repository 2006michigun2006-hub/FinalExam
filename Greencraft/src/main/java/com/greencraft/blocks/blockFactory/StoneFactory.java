package com.greencraft.blocks.blockFactory;

import com.greencraft.blocks.Block;
import com.greencraft.utils.Observer;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
public class StoneFactory implements BlockFactory{
    public Block createBlock(){
        Box box = new Box(1, 1, 1);
        box.setTranslateY(2);
        box.setMaterial(new PhongMaterial(Color.DARKGRAY));
        Block b = new SimpleBlock(box, BlockType.STONE); 
        Observer.getInstance().publish("Created STONE Block");
        return b;
    }
}
