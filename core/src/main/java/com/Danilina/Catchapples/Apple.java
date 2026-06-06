package com.Danilina.Catchapples;

import com.badlogic.gdx.graphics.Texture;

public class Apple extends FallingObject {

    public Apple(float x, float y, float speed, Texture texture) {
        super(x, y, speed, 90f, texture);
    }

    @Override
    public boolean isTouched(float touchX, float touchY) {
        float dx = touchX - x;
        float dy = touchY - y;
        float radius = size / 2;
        return dx * dx + dy * dy <= radius * radius;
    }
}

