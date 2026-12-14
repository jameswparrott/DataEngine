package Engine.Math;

import java.nio.FloatBuffer;

public class Vector2f {

    public static final int LENGTH = 2;
    private float x, y;

    public Vector2f() {
        this(0.0f, 0.0f);
    }

    public Vector2f(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public float len() {
        return (float) Math.sqrt(lenSq());
    }

    public float lenSq() {
        return x * x + y * y;
    }


    public Vector2f norm() {
        float length = this.len();
        if (length == 0.0f) {
            return this;
        }
        return scale(1 / length);
    }

    public Vector2f scale(float scaleFactor) {
        x *= scaleFactor;
        y *= scaleFactor;
        return this;
    }

    public Vector2f add(Vector2f v) {
        x += v.x;
        y += v.y;
        return this;
    }

    public float dot(Vector2f v) {
        return x * v.x + y * v.y;
    }

    public void put(FloatBuffer floatBuffer) {
        floatBuffer.put(x);
        floatBuffer.put(y);
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public Vector2f set(Vector2f v) {
        this.x = v.x;
        this.y = v.y;
        return this;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public boolean approximatelyEquals(Vector2f other, float epsilon) {
        if (!Float.isFinite(epsilon) || epsilon < 0.0f) epsilon = Matrix4f.EPSILON;
        return other != null && Math.abs(x - other.x) <= epsilon && Math.abs(y - other.y) <= epsilon;
    }

    public String toString() {
        return "[" + x + ", " + y + "]";
    }

}
