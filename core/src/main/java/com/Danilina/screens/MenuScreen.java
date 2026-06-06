package com.Danilina.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.Danilina.Catchapples.MyGdxGame;

public class MenuScreen implements Screen {

    private MyGdxGame game;

    public MenuScreen(MyGdxGame game) {
        this.game = game;
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        int w = Gdx.graphics.getWidth();
        int h = Gdx.graphics.getHeight();

        game.batch.begin();

        game.batch.draw(game.backgroundTexture, 0, 0, w, h);

        game.font.setColor(Color.GREEN);
        game.font.draw(game.batch, "Catch Apples!", w / 2f - 140, h / 2f + 140);
        game.font.setColor(Color.WHITE);
        game.font.draw(game.batch, "Tap apple = +1 point", w / 2f - 280, h / 2f + 40);
        game.font.draw(game.batch, "Tap bomb = -1 heart", w / 2f - 280, h / 2f - 30);

        game.font.setColor(Color.YELLOW);
        game.font.draw(game.batch, "Tap to start", w / 2f - 115, h / 2f - 130);

        game.batch.end();

        if (Gdx.input.justTouched()) {
            game.setScreen(new GameScreen(game));
        }
    }

    @Override public void show() {}
    @Override public void resize(int w, int h) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() {}
}

