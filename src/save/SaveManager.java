package save;

import java.io.*;
import engine.GameEngine;

public class SaveManager {

    public static void save(GameEngine engine) {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream("save.dat"))) {
            out.writeObject(engine);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static GameEngine load() {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream("save.dat"))) {
            return (GameEngine) in.readObject();
        } catch (Exception e) {
            return null;
        }
    }
}