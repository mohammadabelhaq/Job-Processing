package edu.najah.cap.advance.assignments.assignment1.prototype;
import java.util.HashMap;
import java.util.Map;

public class EmailJobTemplate implements JobPrototype {

    private String defaultSubject;
    private String defaultBody;
    private Map<String, Object> defaultParams = new HashMap<>();

    public EmailJobTemplate(String defaultSubject, String defaultBody) {
        this.defaultSubject = defaultSubject;
        this.defaultBody = defaultBody;
    }

    public String getDefaultSubject() {
        return defaultSubject;
    }

    public String getDefaultBody() {
        return defaultBody;
    }

    public Map<String, Object> getDefaultParams() {
        return defaultParams;
    }

    @Override
    public JobPrototype clonePrototype() {
        try {
            EmailJobTemplate copy = (EmailJobTemplate) super.clone();
            copy.defaultParams = new HashMap<>(this.defaultParams);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning EmailJobTemplate failed", e);
        }
    }
}