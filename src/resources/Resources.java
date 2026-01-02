package resources;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Resources implements Serializable {

    private Map<String, Integer> values = new HashMap<>();

    public Resources() {
        values.put("Or", 0);
        values.put("Bois", 0);
        values.put("Pierre", 0);
        values.put("Nourriture", 0);
    }

    public void add(String type, int amount) {
        values.put(type, values.get(type) + amount);
    }

    public boolean has(String type, int amount) {
        return values.get(type) >= amount;
    }

    public void consume(String type, int amount) {
        values.put(type, values.get(type) - amount);
    }

    public Map<String, Integer> getAll() {
        return values;
    }
}