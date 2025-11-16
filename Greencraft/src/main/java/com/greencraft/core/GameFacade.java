package com.greencraft.core;
import com.greencraft.blocks.GlowingBlockDecorator;
import com.greencraft.blocks.Block;
import java.util.Optional;
import com.greencraft.blocks.visitor.DamageVisitor;
import com.greencraft.blocks.blockFactory.BlockFactory;
import com.greencraft.blocks.BlockManager;
import com.greencraft.blocks.blockFactory.GrassFactory;
import com.greencraft.blocks.blockFactory.StoneFactory;
import com.greencraft.blocks.blockFactory.WaterFactory;
import com.greencraft.entities.Player;
import com.greencraft.entities.movement.FlyMovement;
import com.greencraft.entities.movement.SlideMovement;
import com.greencraft.entities.movement.WalkMovement;
import com.greencraft.entities.movement.MovementStrategy;
import com.greencraft.utils.Observer;
import com.greencraft.utils.EventLogger;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.input.KeyCode;
public class GameFacade {
    private Group sceneRoot;
    private Player player;
    private BlockManager blockManager;
    private PerspectiveCamera camera;
    public void init(Group root) {
        this.sceneRoot = root;
        this.blockManager = new BlockManager(root);
        this.player = new Player();
        camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-15);
        camera.setTranslateY(-2);
        camera.setNearClip(0.1);
        camera.setFarClip(1000);
        root.getChildren().add(player.getNode());
        Observer.getInstance().subscribe(message -> System.out.println("[Observer] " + message));
        setWalkMovement();
    }
    public PerspectiveCamera getCamera() { 
        return camera; 
    }
    public void createGrassBlockAtPlayer() {
        BlockFactory grassFactory = new GrassFactory();
        var b = grassFactory.createBlock();
        blockManager.addBlockNearPlayer(player, b);
    }
    public void createStoneBlockAtPlayer() {
        BlockFactory stoneFactory = new StoneFactory();
        var b = stoneFactory.createBlock();
        b = new com.greencraft.blocks.GlowingBlockDecorator(b);
        blockManager.addBlockNearPlayer(player, b);
    }
    public void createWaterBlockAtPlayer() {
        BlockFactory waterFactory = new WaterFactory();
        var b = waterFactory.createBlock();
        b = new com.greencraft.blocks.GlowingBlockDecorator(b);
        blockManager.addBlockNearPlayer(player, b);
    }
    //Реализация того самого Strategy патерна который долго сделать не мог, и понять в то же время
    public void setWalkMovement() {
        player.setMovement(new WalkMovement());
        EventLogger.log("Movement set to Walk");
    }
    public void setFlyMovement() {
        player.setMovement(new FlyMovement());
        EventLogger.log("Movement set to Fly");
    }

    public void setSlideMovement() {
        player.setMovement(new SlideMovement());
        EventLogger.log("Movement set to Slide");
    }

    public void movePlayer(KeyCode key) {
        MovementStrategy m = player.getMovement();
        if (m != null) m.moveKey(player, key);
    }
    //Добавление нового функционала
    public void deleteBlockAtPlayer() {
        EventLogger.log("Player hits block (using Visitor)...");
        Optional<Block> blockOpt = blockManager.getLastBlock();
        if (blockOpt.isEmpty()) {
            EventLogger.log("No block to hit.");
            return;
        }
        Block block = blockOpt.get();
        DamageVisitor damageVisitor = new DamageVisitor();
        block.accept(damageVisitor); 
        if (damageVisitor.isBlockDestroyed()) {
            blockManager.destroyBlock(block);
        } else if (!block.isUnbreakable()) {
            EventLogger.log("Block damaged. Hit again!!!");
        }
    }
    public void makeNearestBlockGlowing() {
        EventLogger.log("Added Glowing Decorator.");
        Optional<Block> blockOpt = blockManager.getLastBlock();
        if (blockOpt.isEmpty()) {
            EventLogger.log("No block to make shimmer.");
            return;
        }
        Block block = blockOpt.get();
        if (block instanceof GlowingBlockDecorator) {
             EventLogger.log("Block is already glowing.");
             return;
        }
        GlowingBlockDecorator glowingBlock = new GlowingBlockDecorator(block);
        blockManager.replaceBlock(block, glowingBlock); 
    }    
}