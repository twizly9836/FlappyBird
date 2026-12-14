package ru.samsung.gamestudio;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Skin {

    private String name;
    private int price;
    private String imagePath;
    private Texture texture;

    public Skin(String name, int price, String imagePath) {
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;

        texture = new Texture(imagePath);
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public String[] getFramePaths() {
        return new String[] {
                imagePath,
                imagePath,
                imagePath
        };
    }

    public void drawFrame(
            Batch batch,
            int frame,
            float x,
            float y,
            float width,
            float height
    ) {
        batch.draw(texture, x, y, width, height);
    }

    public void dispose() {
        texture.dispose();
    }
}