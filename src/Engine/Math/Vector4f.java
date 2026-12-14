package Engine.Math;

import java.nio.FloatBuffer;

public class Vector4f {

    public static final int LENGTH = 4;
    private float a, b, c, d;

    public Vector4f() {
        this(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public Vector4f(float a, float b, float c, float d) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }

    public float len() {
        return (float) Math.sqrt(lenSq());
    }

    public float lenSq() {
        return a * a + b * b + c * c + d * d;
    }


    public Vector4f norm() {
        float length = this.len();
        if (length == 0.0f) {
            return this;
        }
        return scale(1 / length);
    }

    public Vector4f scale(float scaleFactor) {
        a *= scaleFactor;
        b *= scaleFactor;
        c *= scaleFactor;
        d *= scaleFactor;
        return this;
    }

    public Vector4f add(Vector4f v) {
        a += v.a;
        b += v.b;
        c += v.c;
        d += v.d;
        return this;
    }

    public float dot(Vector4f v) {
        return a * v.a + b * v.b + c * v.c + d * v.d;
    }

    public void put(FloatBuffer floatBuffer) {
        floatBuffer.put(a);
        floatBuffer.put(b);
        floatBuffer.put(c);
        floatBuffer.put(d);
    }

    public void setA(float a) {
        this.a = a;
    }

    public void setB(float b) {
        this.b = b;
    }

    public void setC(float c) {
        this.c = c;
    }

    public void setD(float d) {
        this.d = d;
    }

    public Vector4f set(Vector4f v) {
        this.a = v.a;
        this.b = v.b;
        this.c = v.c;
        this.d = v.d;
        return this;
    }

    public float getA() {
        return a;
    }

    public float getB() {
        return b;
    }

    public float getC() {
        return c;
    }

    public float getD() {
        return d;
    }

    public boolean approximatelyEquals(Vector4f other, float epsilon) {
        if (!Float.isFinite(epsilon) || epsilon < 0.0f) epsilon = Matrix4f.EPSILON;
        return other != null && Math.abs(a - other.a) <= epsilon && Math.abs(b - other.b) <= epsilon &&
               Math.abs(c - other.c) <= epsilon && Math.abs(d - other.d) <= epsilon;
    }

    public String toString() {
        return "[" + a + ", " + b + ", " + c + ", " + d + "]";
    }

}
