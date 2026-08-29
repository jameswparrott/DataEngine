package Engine;

import static org.lwjgl.glfw.GLFW.*;

public enum Key {
    ESCAPE(GLFW_KEY_ESCAPE),
    SPACE(GLFW_KEY_SPACE),
    LSHIFT(GLFW_KEY_LEFT_SHIFT),
    W(GLFW_KEY_W),
    A(GLFW_KEY_A),
    S(GLFW_KEY_S),
    D(GLFW_KEY_D),
    Q(GLFW_KEY_Q),
    E(GLFW_KEY_E),
    O(GLFW_KEY_O);

    private final int glfwKeyCode;

    Key(int glfwKeyCode) {
        this.glfwKeyCode = glfwKeyCode;
    }

    public int glfwKeyCode() {
        return glfwKeyCode;
    }
}