package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.Skin;
import ru.samsung.gamestudio.components.MovingBackground;

public class ScreenShop implements Screen {

    private MyGdxGame game;

    private MovingBackground background;
    private BitmapFont font;
    private Texture buttonTexture;

    private Skin[] skins;

    private boolean[] purchased = {
            true, false, false, false
    };

    private int selectedSkin = 0;

    private float[] cardX = {
            100, 660, 100, 660
    };

    private float[] cardY = {
            380, 380, 110, 110
    };

    private float cardWidth = 520;
    private float cardHeight = 220;

    private float buttonWidth = 150;
    private float buttonHeight = 55;

    public ScreenShop(MyGdxGame game) {

        this.game = game;

        background = new MovingBackground(
                "background/shop.png"
        );

        font = new BitmapFont();
        font.setColor(Color.WHITE);

        buttonTexture = new Texture(
                "button/button_bg.png"
        );

        skins = new Skin[] {

                new Skin(
                        "Обычная",
                        0,
                        "birdTiles/bird0.png"
                ),

                new Skin(
                        "Осень",
                        250,
                        "Skins/autumn.png"
                ),

                new Skin(
                        "Зима",
                        500,
                        "Skins/winter.png"
                ),

                new Skin(
                        "Лето",
                        1000,
                        "Skins/summer.png"
                )
        };
    }

    public String[] getSelectedSkinFramePaths() {
        return skins[selectedSkin].getFramePaths();
    }

    private String getButtonText(int index) {

        if (!purchased[index]) {
            return "КУПИТЬ";
        }

        if (selectedSkin == index) {
            return "ВЫБРАНА";
        }

        return "ВЫБРАТЬ";
    }

    private void buySkin(int index) {

        if (purchased[index]) {
            selectedSkin = index;
            return;
        }

        int price = skins[index].getPrice();

        if (game.coins >= price) {

            game.coins -= price;

            purchased[index] = true;

            selectedSkin = index;
        }
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float delta) {

        if (Gdx.input.justTouched()) {

            Vector3 touch = new Vector3(
                    Gdx.input.getX(),
                    Gdx.input.getY(),
                    0
            );

            game.camera.unproject(touch);

            // Кнопка назад
            if (touch.x >= 20 && touch.x <= 170 &&
                    touch.y >= 15 && touch.y <= 85) {

                game.setScreen(game.screenMenu);
                return;
            }

            // Кнопки покупки и выбора
            for (int i = 0; i < skins.length; i++) {

                float buttonX = cardX[i] + 330;
                float buttonY = cardY[i] + 35;

                if (touch.x >= buttonX &&
                        touch.x <= buttonX + buttonWidth &&
                        touch.y >= buttonY &&
                        touch.y <= buttonY + buttonHeight) {

                    buySkin(i);
                    break;
                }
            }
        }

        game.camera.update();

        game.batch.setProjectionMatrix(
                game.camera.combined
        );

        ScreenUtils.clear(0, 0, 0, 1);

        game.batch.begin();

        background.draw(game.batch);

        // Заголовок
        font.getData().setScale(2);
        font.draw(game.batch, "MАГАЗИН ПТИЧЕК", 450, 690);

        font.getData().setScale(1.5f);
        font.draw(game.batch,
                "Монеты: " + game.coins,
                950,
                690
        );

        // Карточки птиц
        for (int i = 0; i < skins.length; i++) {

            float x = cardX[i];
            float y = cardY[i];

            // Картинка птицы
            skins[i].drawFrame(
                    game.batch,
                    0,
                    x + 30,
                    y + 45,
                    180,
                    130
            );

            // Название
            font.getData().setScale(1.6f);

            font.draw(
                    game.batch,
                    skins[i].getName(),
                    x + 240,
                    y + 165
            );

            // Кнопка
            float buttonX = x + 330;
            float buttonY = y + 35;

            game.batch.draw(
                    buttonTexture,
                    buttonX,
                    buttonY,
                    buttonWidth,
                    buttonHeight
            );

            // Текст кнопки
            font.getData().setScale(1.1f);

            font.draw(
                    game.batch,
                    getButtonText(i),
                    buttonX + 20,
                    buttonY + 35
            );

            // Цена
            font.getData().setScale(1f);

            font.draw(
                    game.batch,
                    skins[i].getPrice() + " монет",
                    x + 245,
                    y + 95
            );
        }

        // Назад
        font.getData().setScale(1.2f);
        font.draw(game.batch, "НАЗАД", 35, 55);

        game.batch.end();
    }

    @Override
    public void resize(int width, int height) {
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

        background.dispose();
        font.dispose();
        buttonTexture.dispose();

        for (Skin skin : skins) {
            skin.dispose();
        }
    }
}