package edu.najah.cap.advance.assignments.assignment1.prototype;
import java.util.HashMap;
import java.util.Map;

public class ReportJobTemplate implements JobPrototype {

    private String reportType;
    private String outputFormat;
    private Map<String, Object> defaultParams = new HashMap<>();

    public ReportJobTemplate(String reportType, String outputFormat) {
        this.reportType = reportType;
        this.outputFormat = outputFormat;
    }

    public String getReportType() {
        return reportType;
    }

    public String getOutputFormat() {
        return outputFormat;
    }

    public Map<String, Object> getDefaultParams() {
        return defaultParams;
    }

    @Override
    public JobPrototype clonePrototype() {
        try {
            ReportJobTemplate copy = (ReportJobTemplate) super.clone();
            copy.defaultParams = new HashMap<>(this.defaultParams);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning ReportJobTemplate failed", e);
        }
    }
}