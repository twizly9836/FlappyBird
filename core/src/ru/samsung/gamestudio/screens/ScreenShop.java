package ru.samsung.gamestudio.screens;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector3;

import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.Skin;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.components.PointCounter;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenShop implements Screen {
    private static final float CARD_WIDTH = 0;
    private static final float CARD_HEIGHT = 0;
    private static final float BUTTON_WIDTH = 0;
    private static final float BUTTON_HEIGHT = 0;
    public int coins = 100;
    PointCounter pointCounter;
    int gamePoints;
    MovingBackground background;
    MyGdxGame myGdxGame;
    BitmapFont font;

    private static final float
    PREVIEW_WIDTH = 112;
    private static final float
    PREVIEW_HEIGHT = 92;
    private float animationTime;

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
    public String[] getSelectedSkinFramePaths() {
        return skinElements[selectedSkin].getFramePaths();
    }

    public boolean buySkin() {
        return buySkin(0);
    }

    public boolean buySkin(int index) {

        if (index < 0 || index >= skinElements.length)
            return false;

        if (purchased[index]) {
            selectedSkin = index;
            return true;
        }

        int price = skinElements[index].getPrice();

        if (coins < price)
            return false;

        coins -= price;
        purchased[index] = true;
        selectedSkin = index;

        return true;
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


            for (int i = 0; i < skinElements.length; i++) {

                Skin skin = skinElements[i];

                float[] cardX = new float[0];
                float x = cardX[i];
                float[] cardY = new float[0];
                float y = cardY[i];

                // Название сверху
                BitmapFont titleFont = null;
                GlyphLayout title =
                        new GlyphLayout(titleFont, skin.getName());

                titleFont.draw(
                        myGdxGame.batch,
                        title,
                        x + (CARD_WIDTH - title.width) / 2f,
                        y + CARD_HEIGHT - 18
                );

                // Три изображения птицы
                float previewY = y + 100;

                for (int pose = 0; pose < 3; pose++) {

                    float px = x + 48 + pose * 150;

                    skin.drawFrame(
                            myGdxGame.batch,
                            pose,
                            px,
                            previewY,
                            PREVIEW_WIDTH,
                            PREVIEW_HEIGHT
                    );
                }

                // Кнопка покупки
                float buttonX =
                        x + (CARD_WIDTH - BUTTON_WIDTH) / 2f;

                float buttonY = y + 10;

                TextureRegion buttonTexture = null;
                myGdxGame.batch.draw(
                        buttonTexture,
                        buttonX,
                        buttonY,
                        BUTTON_WIDTH,
                        BUTTON_HEIGHT
                );

                // Текст кнопки
                font.getData().setScale(1.15f);

                GlyphLayout action =
                        new GlyphLayout(font, getButtonText(i));

                font.draw(
                        myGdxGame.batch,
                        action,
                        buttonX + (BUTTON_WIDTH - action.width) / 2f,
                        buttonY + 48
                );

                // Цена внизу
                String priceText =
                        skin.getPrice() == 0
                                ? "БЕСПЛАТНО"
                                : skin.getPrice() + " МОНЕТ";

                font.getData().setScale(0.9f);

                GlyphLayout price =
                        new GlyphLayout(font, priceText);

                font.draw(
                        myGdxGame.batch,
                        price,
                        buttonX + (BUTTON_WIDTH - price.width) / 2f,
                        buttonY + 17
                );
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

        if (!purchased[index])
            return "КУПИТЬ";

        return selectedSkin == index
                ? "ВЫБРАНА"
                : "ВЫБРАТЬ";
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
