package com.Danilina.Catchapples;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.Danilina.screens.MenuScreen;

public class MyGdxGame extends Game {

    public SpriteBatch batch;
    public BitmapFont font;

    public Texture appleTexture;
    public Texture bombTexture;
    public Texture basketTexture;
    public Texture backgroundTexture;

    @Override
    public void create() {
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.getData().setScale(3f);

        appleTexture     = new Texture(Gdx.files.internal("apple.png"));
        bombTexture      = new Texture(Gdx.files.internal("bomb.png"));
        basketTexture    = new Texture(Gdx.files.internal("basket.png"));
        backgroundTexture = new Texture(Gdx.files.internal("background.jpg"));

        setScreen(new MenuScreen(this));
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
        appleTexture.dispose();
        bombTexture.dispose();
        basketTexture.dispose();
        backgroundTexture.dispose();
    }
}
