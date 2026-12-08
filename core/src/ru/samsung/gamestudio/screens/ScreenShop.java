package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector3;

import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.Skin;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.components.PointCounter;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenShop implements Screen {
    public int coins = 100;
    PointCounter pointCounter;
    int gamePoints;
    MovingBackground background;
    MyGdxGame myGdxGame;
    BitmapFont font;


    private TextButton buttonShop;

    Skin[] skinElements;
    public String[] skins = {"Skins/spring.png", "Skins/winter.png", "Skins/autumn.png", "Skins/summer.png"};
    Skin spring = new Skin("Spring", 50, "birdTiles/bird0.png");
    Skin autumn = new Skin("Autumn", 250, "birdTiles/bird0.png");
    Skin winter = new Skin("Winter", 500, "birdTiles/bird0.png");
    Skin summer = new Skin("Summer", 1000, "birdTiles/bird0.png");
    public int[] prices = {100, 250,500, 1000 };

    public boolean[] purchased = {true, false, false, false };

    public int selectedSkin = 0;
    private float[] buttonX = {100, 100, 100, 100};
    private float[] buttonY = {300, 220, 140, 60};
    private float buttonWidth = 150;
    private float buttonHeight = 50;


    public ScreenShop(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        this.buttonShop = new TextButton(100, 300, "Shop");
        background = new MovingBackground("background/shop.png");
        font = new BitmapFont();
        skinElements = new Skin[] {
                spring, autumn, winter, summer
        };

    }

    public boolean buySkin() {
        return buySkin(0);
    }

    public boolean buySkin(int i) {
        boolean result = true;

        if (purchased[i]) {
            selectedSkin = i;
            return true;
        }
         else {
            if (coins >= prices[i]) {
                coins -= prices[i];
                purchased[i] = true;
                selectedSkin = i;
                return true;
            } else {
                result = false;
            }

            return result;
        }
    }


    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            Vector3 touch = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            touch.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            myGdxGame.camera.unproject(touch);


            for (int i = 0; i < skins.length; i++) {

                if (touch.x >= buttonX[i] && touch.x <= buttonX[i] + buttonWidth &&
                        touch.y >= buttonY[i] && touch.y <= buttonY[i] + buttonHeight) {

                    if (buySkin(i)) {
                        // Успешная покупка/выбор
                        System.out.println("Skin " + skins[i] + " selected!");
                        break;
                    } else {
                        // Не хватило денег
                        System.out.println("Not enough coins!");
                        break;
                    }
                }
            }
        }

        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix((myGdxGame.camera.combined));

        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        font.draw(myGdxGame.batch, "Coins: " + myGdxGame.coins, 20, 700);
        for (int i = 0; i < skins.length; i++) {
            font.draw(myGdxGame.batch, skins[i], 20, buttonY[i] + 30);
            String btnText = getButtonText(i);
            font.draw(myGdxGame.batch, skins[i], 10, buttonX[i] + 30);
            skinElements[i].draw(myGdxGame.batch);

        }
        myGdxGame.batch.end();

    }
    private String getButtonText(int index) {
        if (purchased[index]) {
            return selectedSkin == index ? "Equipped" : "Equip";
        } else {
            return "Buy: " + prices[index];
        }
    }











    @Override
    public void resize(int width, int height) {
        myGdxGame.camera.viewportWidth = width;
        myGdxGame.camera.viewportHeight = height;
        myGdxGame.camera.update();

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
            buttonShop.dispose();
            font.dispose();

    }
}
