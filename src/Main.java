import Engine.Engine;
import Game.Game;
import Game.SceneTest;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
        SceneTest sceneTest = new SceneTest();
        Engine engine = new Engine(sceneTest);
        engine.start();
    }

}