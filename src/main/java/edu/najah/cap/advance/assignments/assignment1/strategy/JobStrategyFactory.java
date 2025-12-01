package edu.najah.cap.advance.assignments.assignment1.strategy;
import edu.najah.cap.advance.assignments.assignment1.JobType;

public class JobStrategyFactory {

    public JobStrategy getStrategy(JobType type) {
        switch (type) {
            case EMAIL:
                return new EmailJobStrategy();
            case DATA_PROCESSING:
                return new DataProcessingStrategy();
            case REPORT:
                return new ReportGenerationStrategy();
            default:
                throw new IllegalArgumentException("Unsupported job type: " + type);
        }
    }
}