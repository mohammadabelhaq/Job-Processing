package edu.najah.cap.advance.assignments.assignment1;
import java.util.Map;

public class Job {

    private final String id;
    private final JobType type;
    private final Map<String, Object> parameters;

    public Job(String id, JobType type, Map<String, Object> parameters) {
        this.id = id;
        this.type = type;
        this.parameters = parameters;
    }

    public String getId() {
        return id;
    }

    public JobType getType() {
        return type;
    }

    public Map<String, Object> getParameters() {
        return parameters;
    }
}