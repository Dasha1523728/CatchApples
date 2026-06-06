package com.Danilina.Catchapples;

import com.badlogic.gdx.graphics.Texture;

public class Bomb extends FallingObject {

    public Bomb(float x, float y, float speed, Texture texture) {
        super(x, y, speed, 120f, texture);
    }

    @Override
    public boolean isTouched(float touchX, float touchY) {
        float half = size / 2;
        return touchX >= x - half && touchX <= x + half
            && touchY >= y - half && touchY <= y + half;
    }
}
