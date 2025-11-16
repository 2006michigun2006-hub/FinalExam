package com.greencraft.blocks.blockFactory;
import com.greencraft.blocks.Block;
import com.greencraft.utils.Observer;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;

public class WaterFactory implements BlockFactory{
    public Block createBlock(){
        Box box = new Box(1, 1, 1);
        box.setTranslateY(2);
        box.setMaterial(new PhongMaterial(Color.DEEPSKYBLUE));
        Block b = new SimpleBlock(box, BlockType.WATER);
        Observer.getInstance().publish("Created WATER block");
        return b;
    }
}
