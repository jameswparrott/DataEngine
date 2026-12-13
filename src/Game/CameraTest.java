package Game;

import Engine.*;
import Engine.Math.Quaternionf;
import Engine.Math.Vector2f;
import Engine.Math.Vector3f;
import Engine.Rendering.*;

public class CameraTest implements IEngineLogic {

    Model model;
    Entity entity;
    Vector3f newCameraPosition;
    Quaternionf newCameraRotation;
    Quaternionf updateRotation;
    boolean windowHasCursor = false;
    final static Vector3f Y_AXIS = new Vector3f(0, 1, 0);
    final static Vector3f NEG_Y_AXIS = new Vector3f(0, -1, 0);
    final static Vector3f ZERO = new Vector3f();
    final static Quaternionf IDENTITY = new Quaternionf();

    Camera cam1;
    Camera cam2;
    Camera activeCamera;

    Vector3f moveVector;
    Vector2f lookVector;

    Vector3f forward, backward, left, right;

    public CameraTest() {
        Quaternionf rot1 = new Quaternionf();
        rot1.initRotation((float) Math.toRadians(90), Y_AXIS);
        cam1 = new Camera(new Vector3f(-0.5f, -0.1f, 0), rot1);
        cam2 = new Camera(new Vector3f(0, 0.1f, 0.5f));
        activeCamera = cam1;

        newCameraPosition = new Vector3f();
        newCameraRotation = new Quaternionf();
        updateRotation = new Quaternionf();

        moveVector = new Vector3f();
        lookVector = new Vector2f();

        forward = new Vector3f();
        backward = new Vector3f();
        right = new Vector3f();
        left = new Vector3f();
    }

    @Override
    public void init(Scene scene, Renderer renderer) {
        scene.setCamera(activeCamera);
        model = ModelLoader.loadModel("m_TeaSet", "rsc/models/tea_set_01_1k/tea_set_01_1k.gltf", scene.getTextureCache());
        scene.addModel(model);
        entity = new Entity("e_TeaSet", model.getId());
        scene.addEntity(entity);
        entity.updateModel();

        Model textModel = TextLoader.loadModel("m_Text", "rsc/textures/AdventurerFontBitmap.png", "Q", 16, 16, scene.getTextureCache());
        scene.addModel(textModel);
        Entity textEntity = new Entity("e_Text", textModel.getId());
        scene.addEntity(textEntity);
        textEntity.updateModel();

        System.out.println(scene.getTextureCache().asList());
    }

    @Override
    public void input(Input input, Scene scene, float deltaTimeSeconds) {
        newCameraPosition.set(scene.getCamera().getPosition());
        newCameraRotation.set(scene.getCamera().getRotation());

        scene.getCamera().getForward(forward);
        forward.setY(0);
        forward.norm();
        backward.set(forward).scale(-1.0f);
        scene.getCamera().getRight(right);
        left.set(right).scale(-1.0f);

        float moveAmount = deltaTimeSeconds * 0.1f;
        float lookAmount = deltaTimeSeconds * 0.5f;

        moveVector.set(ZERO);
        updateRotation.set(IDENTITY);
        if (input.isKeyHeld(Key.W)) {
            moveVector.add(forward);
        }
        if (input.isKeyHeld(Key.S)) {
            moveVector.add(backward);
        }
        if (input.isKeyHeld(Key.A)) {
            moveVector.add(left);
        }
        if (input.isKeyHeld(Key.D)) {
            moveVector.add(right);
        }
        if (input.isKeyHeld(Key.SPACE)) {
            moveVector.add(Y_AXIS);
        }
        if (input.isKeyHeld(Key.LSHIFT)) {
            moveVector.add(NEG_Y_AXIS);
        }
        if (moveVector.lenSq() != 0 && moveVector.lenSq() != 1) {
            moveVector.norm();
        }
        if (input.getMouseDelta().lenSq() != 0 && windowHasCursor) {
            lookVector.set(input.getMouseDelta());
            lookVector.scale(lookAmount);
            updateRotation.initRotation(lookVector.getY(), right);
            newCameraRotation.mul(updateRotation);
            updateRotation.initRotation(lookVector.getX(), Y_AXIS);
            newCameraRotation.mul(updateRotation);
            newCameraRotation.norm();
        }
        if (input.isButtonPressed(Button.LEFT) && windowHasCursor) {
            System.out.println("Pew");
        }
        if (input.isButtonPressed(Button.LEFT) && !windowHasCursor) {
            windowHasCursor = true;
        }
        if (input.isKeyPressed(Key.Q) && windowHasCursor) {
            windowHasCursor = false;
        }
        if (input.isKeyPressed(Key.E)) {
            if (activeCamera.equals(cam1)) {
                activeCamera = cam2;
            } else {
                activeCamera = cam1;
            }
        }
        moveVector.scale(moveAmount);
        newCameraPosition.add(moveVector);
    }

    @Override
    public void update(Window window, Scene scene, float deltaTimeSeconds) {
        if (windowHasCursor && window.isCursorNormal()) {
            window.disableCursor();
        }
        if (!windowHasCursor && !window.isCursorNormal()) {
            window.normalCursor();
        }
        //entity.updateModel();
        Camera camera = scene.getCamera();
        camera.setRotation(newCameraRotation);
        camera.setPosition(newCameraPosition);
        camera.updateView();
        scene.setCamera(activeCamera);
    }

    @Override
    public void cleanup() {

    }

}
