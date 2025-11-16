package com.greencraft.blocks;
import javafx.animation.AnimationTimer;
import javafx.scene.effect.ColorAdjust;
public class GlowingBlockDecorator extends BlockDecorator {
    private AnimationTimer glowingTimer;
    private ColorAdjust colorAdjust;
    public GlowingBlockDecorator(Block inner) {
        super(inner);
        this.colorAdjust = new ColorAdjust();
        this.node.setEffect(colorAdjust); 
        startGlowing();
    }
    private void startGlowing() {
        glowingTimer = new AnimationTimer() {
            private long lastUpdate = 0;
            private double brightness = 0.0;
            private boolean increasing = true;
            public void handle(long now) {
                if(now - lastUpdate < 30_000_000) { 
                    return;
                }
                if(increasing) {
                    brightness += 0.05;
                    if(brightness > 0.4) {
                        increasing = false;
                    }
                } 
                else {
                    brightness -= 0.05;
                    if(brightness < -0.2) {
                        increasing = true;
                    }
                }
                colorAdjust.setBrightness(brightness);
                lastUpdate = now;
            }
        };
        glowingTimer.start();
    }
    public void stopGlowing() {
        if(glowingTimer != null) {
            glowingTimer.stop();
        }
        this.node.setEffect(null); 
    }
}