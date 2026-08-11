package Engine;

import static org.lwjgl.glfw.GLFW.*;

public enum Button {
    LEFT(GLFW_MOUSE_BUTTON_1),
    RIGHT(GLFW_MOUSE_BUTTON_2),
    MIDDLE(GLFW_MOUSE_BUTTON_3);

    private final int glfwButtonCode;

    Button(int glfwButtonCode) {
        this.glfwButtonCode = glfwButtonCode;
    }

    public int glfwButtonCode() {
        return glfwButtonCode;
    }
}