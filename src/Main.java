import Engine.Engine;
import Game.Game;
import Game.SceneTest;
import Game.CameraTest;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
        SceneTest sceneTest = new SceneTest();
        CameraTest cameraTest = new CameraTest();
        Engine engine = new Engine(cameraTest);
        engine.start();
    }

}