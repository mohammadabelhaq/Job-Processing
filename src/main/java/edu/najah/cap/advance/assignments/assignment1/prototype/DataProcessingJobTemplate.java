package edu.najah.cap.advance.assignments.assignment1.prototype;
import java.util.HashMap;
import java.util.Map;

public class DataProcessingJobTemplate implements JobPrototype {

    private String dataSource;
    private String transformationPipeline;
    private Map<String, Object> defaultParams = new HashMap<>();

    public DataProcessingJobTemplate(String dataSource, String transformationPipeline) {
        this.dataSource = dataSource;
        this.transformationPipeline = transformationPipeline;
    }

    public String getDataSource() {
        return dataSource;
    }

    public String getTransformationPipeline() {
        return transformationPipeline;
    }

    public Map<String, Object> getDefaultParams() {
        return defaultParams;
    }

    @Override
    public JobPrototype clonePrototype() {
        try {
            DataProcessingJobTemplate copy = (DataProcessingJobTemplate) super.clone();
            copy.defaultParams = new HashMap<>(this.defaultParams);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning DataProcessingJobTemplate failed", e);
        }
    }
}