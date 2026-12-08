package ru.samsung.gamestudio;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

import ru.samsung.gamestudio.characters.Bird;

public class Skin  {
    private String name;
    private int price;
    private String imagePath;
    Texture texture;
    int x, y;
    int textX, textY;
    int buttonWidth, buttonHeight;
    int textWidth, textHeight;
    BitmapFont font;
    public Skin(String name, int price,String imagePath) {
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;
        font = new BitmapFont();
        font.getData().scale(5f);
        font.setColor(Color.WHITE);
        texture = new Texture(imagePath);
        buttonWidth = buttonHeight = 100;
    }
    public void draw(Batch batch) {
        batch.draw(texture, x, y, buttonWidth, buttonHeight);
        //font.draw(batch, text, textX, textY);
    }

}
