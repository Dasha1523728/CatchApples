package com.Danilina.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.Danilina.Catchapples.MyGdxGame;

public class GameOverScreen implements Screen {

    private MyGdxGame game;
    private int finalScore;

    public GameOverScreen(MyGdxGame game, int finalScore) {
        this.game = game;
        this.finalScore = finalScore;
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        int w = Gdx.graphics.getWidth();
        int h = Gdx.graphics.getHeight();

        game.batch.begin();

        game.batch.draw(game.backgroundTexture, 0, 0, w, h);

        game.font.setColor(Color.RED);
        game.font.draw(game.batch, "Game Over!", w / 2f - 130, h / 2f + 130);

        game.font.setColor(Color.YELLOW);
        game.font.draw(game.batch, "Your score: " + finalScore, w / 2f - 145, h / 2f + 20);

        game.font.setColor(Color.WHITE);
        game.font.draw(game.batch, "Tap to play again", w / 2f - 170, h / 2f - 110);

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

