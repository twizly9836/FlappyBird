package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Bird {
    private int jumpHeight;
    private final int maxHeightOfJump = 100;
    private boolean jump;

    private int width;
    private int height;
    private int x, y;
    private int speed;
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
    public void setY(int value) {
        y = value;
    }

    private int frameCounter;


    private Texture[] framesArray;

    private Texture[] selectedSkinFrames;
    private String[] selectedSkinPath;

    public Bird(int x, int y, int speed, int width, int height){
        this.x = x;
        this.y = y;
        this.height = height;
        this.width = width;
        this.speed = speed;
        framesArray = new Texture[]{
                new Texture("birdTiles/bird0.png"),
                new Texture("birdTiles/bird1.png"),
                new Texture("birdTiles/bird2.png"),

        };
    }

    public void fly() {
        if (y >= jumpHeight) {
            jump = false;
        }

        if (jump) {
            y += speed;
        } else {
            y -= speed;
        }
    }

    public void draw(Batch batch) {

        int frameIndex = (frameCounter / 8) % 3;

        if (selectedSkinFrames == null) {

            batch.draw(
                    framesArray[frameIndex],
                    x, y, width, height
            );

        } else {

            Texture frame =
                    selectedSkinFrames[
                            frameIndex % selectedSkinFrames.length
                            ];

            batch.draw(frame, x, y, width, height);
        }

        frameCounter++;
    }

    public void dispose() {
        for (Texture frame : framesArray) {
            frame.dispose();
        }
        if (selectedSkinFrames != null) {
            for (Texture frame : selectedSkinFrames) {
                frame.dispose();
            }
        }
    }
    public void onClick() {
        jump = true;
        jumpHeight = maxHeightOfJump + y;
    }
    public boolean isInField() {
        if (y + height < 0) return false;
        if (y > SCR_HEIGHT) return false;

        return true;
    }

    public void setSkin(String imagePath) {
        setSkin(new String[] {
                imagePath,
                imagePath,
                imagePath
        });
    }
    public void setSkin(String[] paths) {

        if (paths == null || paths.length == 0) {
            return;
        }

        if (selectedSkinPath != null &&
                java.util.Arrays.equals(selectedSkinPath, paths)) {
            return;
        }

        Texture[] newFrames = new Texture[paths.length];

        for (int i = 0; i < paths.length; i++) {
            newFrames[i] = new Texture(paths[i]);
        }

        if (selectedSkinFrames != null) {
            for (Texture texture : selectedSkinFrames) {
                texture.dispose();
            }
        }

        selectedSkinFrames = newFrames;
        selectedSkinPath = paths.clone();
    }



}
