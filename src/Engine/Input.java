package Engine;

import Engine.Math.Vector2f;

import java.util.Arrays;

import static org.lwjgl.glfw.GLFW.*;

public class Input {

    public enum Key {
        ESCAPE(GLFW_KEY_ESCAPE),
        SPACE(GLFW_KEY_SPACE),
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

    private static final Key[] glfwKeys = new Key[GLFW_KEY_LAST + 1];
    private static final Button[] glfwButtons = new Button[GLFW_MOUSE_BUTTON_LAST + 1];

    public boolean[] keyPressed;
    public boolean[] keyReleased;
    public boolean[] keyHeld;

    public boolean[] buttonPressed;
    public boolean[] buttonReleased;
    public boolean[] buttonHeld;

    private double lastPositionX, lastPositionY;

    private final Vector2f mouseDelta;

    public Input() {

        for (Key key : Key.values()) {
            glfwKeys[key.glfwKeyCode()] = key;
        }
        for (Button button : Button.values()) {
            glfwButtons[button.glfwButtonCode()] = button;
        }

        keyPressed = new boolean[Key.values().length];
        keyReleased = new boolean[Key.values().length];
        keyHeld = new boolean[Key.values().length];

        buttonPressed = new boolean[Button.values().length];
        buttonReleased = new boolean[Button.values().length];
        buttonHeld = new boolean[Button.values().length];

        lastPositionX = 0;
        lastPositionY = 0;

        mouseDelta = new Vector2f(0, 0);

    }

    public void keyEvent(int key, int action) {
        Key mappedKey = glfwKeys[key];
        if (mappedKey == null) {
            return;
        }
        switch (action) {
            case GLFW_PRESS -> {
                keyPressed[mappedKey.ordinal()] = true;
                keyHeld[mappedKey.ordinal()] = true;
            }
            case GLFW_RELEASE -> {
                keyReleased[mappedKey.ordinal()] = true;
                keyHeld[mappedKey.ordinal()] = false;
            }
        }
    }

    public void buttonEvent(int button, int action) {
        Button mappedButton = glfwButtons[button];
        if (mappedButton == null) {
            return;
        }
        switch (action) {
            case GLFW_PRESS -> {
                buttonPressed[mappedButton.ordinal()] = true;
                buttonHeld[mappedButton.ordinal()] = true;
            }
            case GLFW_RELEASE -> {
                buttonReleased[mappedButton.ordinal()] = true;
                buttonHeld[mappedButton.ordinal()] = false;
            }
        }
    }

    public void mouseEvent(double currentPositionX, double currentPositionY) {
        mouseDelta.setX((float) (currentPositionX - lastPositionX));
        mouseDelta.setY((float) (currentPositionY - lastPositionY));
        lastPositionX = currentPositionX;
        lastPositionY = currentPositionY;
    }

    public void setLastPositions(float lastPositionX, float lastPositionY) {
        this.lastPositionX = lastPositionX;
        this.lastPositionY = lastPositionY;
    }

    public void update() {
        mouseDelta.setX(0);
        mouseDelta.setY(0);
        Arrays.fill(keyPressed, false);
        Arrays.fill(keyReleased, false);
        Arrays.fill(buttonPressed, false);
        Arrays.fill(buttonReleased, false);
    }

    public boolean isKeyPressed(Key key) {
        return keyPressed[key.ordinal()];
    }

    public boolean isKeyReleased(Key key) {
        return keyReleased[key.ordinal()];
    }

    public boolean isKeyHeld(Key key) {
        return keyHeld[key.ordinal()];
    }

    public boolean isButtonPressed(Button button) {
        return buttonPressed[button.ordinal()];
    }

    public boolean isButtonReleased(Button button) {
        return buttonReleased[button.ordinal()];
    }

    public boolean isButtonHeld(Button button) {
        return buttonHeld[button.ordinal()];
    }

    public Vector2f getMouseDelta() {
        return mouseDelta;
    }

}
