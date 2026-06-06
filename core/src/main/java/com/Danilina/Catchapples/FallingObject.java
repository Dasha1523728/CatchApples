package com.Danilina.Catchapples;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class FallingObject {
    protected float x, y;
    protected float speed;
    protected float size;
    protected Texture texture;
    protected boolean active;

    public FallingObject(float x, float y, float speed, float size, Texture texture) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.size = size;
        this.texture = texture;
        this.active = true;
    }

    public void update(float delta) {
        y -= speed * delta;
    }

    public void draw(SpriteBatch batch) {
        if (active) {
            batch.draw(texture, x - size/2, y - size/2, size, size);
        }
    }

    public boolean isTouched(float touchX, float touchY) {
        float half = size / 2;
        return touchX >= x - half && touchX <= x + half
            && touchY >= y - half && touchY <= y + half;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getSize() {
        return size;
    }

    public float getSpeed() {
        return speed;
    }
}
