package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

import java.util.Random;

import ru.samsung.gamestudio.characters.Bird;

public class Tube {
    private Texture textureUpperTube;
    private Texture textureDownTube;
    private int width = 200;
    private int height = 700;
    private int gapHeight = 400;
    private int gapY;
    private int padding = 100;
    private Random random;
    private int distanceBetweenTubes;
    private int x;
    private int speed = 10;
    private boolean isPointReceived;
    public Tube(int tubeCount, int tubeIdx) {
        random = new Random();

        gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;

        textureUpperTube = new Texture("tubes/tube_flipped.png");
        textureDownTube = new Texture("tubes/tube.png");

    }
    public void setPointReceived() {
        isPointReceived = true;
    }

    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }
    public void move() {
        x -= speed;
        if (x < -width) {
            isPointReceived = false;
            x = SCR_WIDTH + distanceBetweenTubes;
            gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        }
    }



    public void dispose() {
        textureUpperTube.dispose();
        textureDownTube.dispose();
    }
    public boolean isHit(Bird bird) {

        boolean horizontalOverlap =
                bird.getX() + bird.getWidth() > x &&
                        bird.getX() < x + width;

        if (!horizontalOverlap) {
            return false;
        }

        int birdBottom = bird.getY();
        int birdTop = bird.getY() + bird.getHeight();

        int gapBottom = gapY - gapHeight / 2;
        int gapTop = gapY + gapHeight / 2;

        return birdBottom < gapBottom ||
                birdTop > gapTop;
    }

    public boolean needAddPoint(Bird bird) {
        return bird.getX() > x + width && !isPointReceived;
    }




}

