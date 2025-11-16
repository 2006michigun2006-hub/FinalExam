package com.greencraft.blocks;
import com.greencraft.blocks.visitor.BlockVisitor;
public abstract class BlockDecorator extends Block {
    protected Block inner; 
    public BlockDecorator(Block inner) {
        super(); 
        this.inner = inner;
        this.node = inner.getNode(); 
        this.type = inner.getType(); 
        this.maxHP = inner.maxHP;
        this.currentHP = inner.currentHP;
    }
    public void accept(BlockVisitor visitor) { 
        inner.accept(visitor); 
    }
    public boolean takeDamage(int dama) {
        boolean destroyed = inner.takeDamage(dama);
        this.currentHP = inner.getCurrentHP(); 
        return destroyed;
    }
}