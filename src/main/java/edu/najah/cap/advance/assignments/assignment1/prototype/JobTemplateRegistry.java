package edu.najah.cap.advance.assignments.assignment1.prototype;
import java.util.HashMap;
import java.util.Map;

public class JobTemplateRegistry {

    private final Map<String, JobPrototype> registry = new HashMap<>();

    public void register(String key, JobPrototype prototype) {
        registry.put(key, prototype);
    }

    public JobPrototype get(String key) {
        JobPrototype prototype = registry.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("No prototype registered for key: " + key);
        }
        return prototype.clonePrototype();
    }
}