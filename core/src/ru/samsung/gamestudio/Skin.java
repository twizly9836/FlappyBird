package ru.samsung.gamestudio;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Skin {

    private final String name;
    private final int price;
    private final String[] framePaths;
    private final Texture[] frames = new Texture[3];

    public Skin(String name, int price, String season) {
        this.name = name;
        this.price = price;

        this.framePaths = new String[] {
                "Skins/" + season + "_fly0.png",
                "Skins/" + season + "_fly1.png",
                "Skins/" + season + "_fly2.png"
        };

        for (int i = 0; i < frames.length; i++) {
            frames[i] = new Texture(framePaths[i]);
        }
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public String[] getFramePaths() {
        return framePaths.clone();
    }

    public void drawFrame(
            Batch batch,
            int frame,
            float x,
            float y,
            float width,
            float height
    ) {
        batch.draw(
                frames[Math.floorMod(frame, frames.length)],
                x, y, width, height
        );
    }

    public void dispose() {
        for (Texture frame : frames) {
            frame.dispose();
        }
    }

    public void draw(SpriteBatch batch) {
    }
}