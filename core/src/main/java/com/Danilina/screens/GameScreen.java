package com.Danilina.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;

import java.util.ArrayList;
import java.util.Iterator;

import com.Danilina.Catchapples.Apple;
import com.Danilina.Catchapples.Bomb;
import com.Danilina.Catchapples.FallingObject;
import com.Danilina.Catchapples.MyGdxGame;

public class GameScreen implements Screen {

    private MyGdxGame game;
    private ArrayList<FallingObject> objects;

    private int score;
    private int lives;
    private int maxLives = 3;
    private boolean gameOver;
    private float spawnTimer = 0;
    private float spawnDelay = 1.2f;
    private float speed = 250f;
    private float timePlayed = 0;
    private float basketX;
    private final float BASKET_WIDTH  = 200f;
    private final float BASKET_HEIGHT = 110f;
    private final float BASKET_Y      = 80f;

    private int screenW, screenH;
    private float gameOverTimer = 0;
    private boolean switchingScreen = false;
    private boolean alreadyHit = false;
    private final float GAME_OVER_LEVEL = 100f;
    private Texture heartFullTexture;
    private Texture heartEmptyTexture;
    private final float HEART_SIZE = 40f;
    private final float HEART_PADDING = 10f;
    private final float SPEED_INCREASE_RATE = 5f;
    private final float SPAWN_DELAY_REDUCTION = 0.005f;
    private final float MIN_SPAWN_DELAY = 0.7f;
    private final float MAX_SPEED = 500f;

    public GameScreen(MyGdxGame game) {
        this.game    = game;
        this.objects = new ArrayList<>();
        this.score   = 0;
        this.lives   = maxLives;
        this.gameOver = false;
        this.basketX  = Gdx.graphics.getWidth() / 2f;

        heartFullTexture = new Texture(Gdx.files.internal("heart_full.png"));
        heartEmptyTexture = new Texture(Gdx.files.internal("heart_empty.png"));
    }

    @Override
    public void show() {
        screenW = Gdx.graphics.getWidth();
        screenH = Gdx.graphics.getHeight();
        gameOverTimer = 0;
        switchingScreen = false;
        alreadyHit = false;
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (!gameOver && !switchingScreen) {
            update(delta);
        }

        if (gameOver && !switchingScreen) {
            switchingScreen = true;
            gameOverTimer = 0;
        }

        if (switchingScreen) {
            gameOverTimer += delta;
            if (gameOverTimer >= 0.5f) {
                game.setScreen(new GameOverScreen(game, score));
            }
        }

        draw();
    }

    private void update(float delta) {
        timePlayed += delta;

        speed = 250f + timePlayed * SPEED_INCREASE_RATE;
        if (speed > MAX_SPEED) {
            speed = MAX_SPEED;
        }

        spawnDelay = 1.2f - timePlayed * SPAWN_DELAY_REDUCTION;
        if (spawnDelay < MIN_SPAWN_DELAY) {
            spawnDelay = MIN_SPAWN_DELAY;
        }

        if (Gdx.input.isTouched()) {
            basketX = Gdx.input.getX();
            basketX = MathUtils.clamp(basketX, BASKET_WIDTH / 2, screenW - BASKET_WIDTH / 2);
        }
        spawnTimer += delta;
        if (spawnTimer >= spawnDelay) {
            spawnTimer = 0;
            spawnNewObject();
        }

        Iterator<FallingObject> it = objects.iterator();
        while (it.hasNext()) {
            FallingObject obj = it.next();
            obj.update(delta);
            if (!obj.isActive()) {
                it.remove();
            }
        }
        checkFallenApples();

        if (!Gdx.input.justTouched()) {
            alreadyHit = false;
        }

        if (Gdx.input.justTouched() && !gameOver) {
            float tx = Gdx.input.getX();
            float ty = screenH - Gdx.input.getY();
            handleTap(tx, ty);
        }
    }

    private void spawnNewObject() {
        float x = MathUtils.random(80f, screenW - 80f);
        float y = screenH + 60f;

        if (MathUtils.random() < 0.35f) {
            objects.add(new Bomb(x, y, speed, game.bombTexture));
        } else {
            objects.add(new Apple(x, y, speed, game.appleTexture));
        }
    }

    private void handleTap(float tx, float ty) {
        if (alreadyHit) return;

        Iterator<FallingObject> it = objects.iterator();
        while (it.hasNext()) {
            FallingObject obj = it.next();
            if (obj.isTouched(tx, ty)) {
                if (obj instanceof Apple) {
                    score++;
                    obj.setActive(false);
                    it.remove();
                    alreadyHit = true;
                    return;
                } else if (obj instanceof Bomb) {
                    lives--;
                    obj.setActive(false);
                    it.remove();
                    alreadyHit = true;

                    if (lives <= 0) {
                        gameOver = true;
                    }
                    return;
                }
            }
        }
    }

    private void checkFallenApples() {
        Iterator<FallingObject> it = objects.iterator();
        while (it.hasNext()) {
            FallingObject obj = it.next();
            if (obj instanceof Apple) {
                float appleBottom = obj.getY() - obj.getSize() / 2;

                if (appleBottom <= GAME_OVER_LEVEL) {
                    lives--;
                    it.remove();

                    if (lives <= 0) {
                        gameOver = true;
                        return;
                    }
                }
            }
        }
    }

    private void draw() {
        game.batch.begin();

        game.batch.draw(game.backgroundTexture, 0, 0, screenW, screenH);

        game.batch.draw(game.basketTexture,
            basketX - BASKET_WIDTH / 2, BASKET_Y,
            BASKET_WIDTH, BASKET_HEIGHT);

        for (FallingObject obj : objects) {
            obj.draw(game.batch);
        }

        game.font.setColor(Color.WHITE);
        game.font.draw(game.batch, "Score: " + score, 30, screenH - 30);

        float heartX = screenW - 60;
        float heartY = screenH - 45;

        for (int i = 0; i < maxLives; i++) {
            float currentX = heartX - (i * (HEART_SIZE + HEART_PADDING));

            if (i < lives) {
                game.batch.draw(heartFullTexture, currentX, heartY, HEART_SIZE, HEART_SIZE);
            } else {
                game.batch.draw(heartEmptyTexture, currentX, heartY, HEART_SIZE, HEART_SIZE);
            }
        }

        game.batch.end();
    }

    @Override
    public void resize(int w, int h) {
        screenW = w;
        screenH = h;
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        if (heartFullTexture != null) heartFullTexture.dispose();
        if (heartEmptyTexture != null) heartEmptyTexture.dispose();
    }
}
