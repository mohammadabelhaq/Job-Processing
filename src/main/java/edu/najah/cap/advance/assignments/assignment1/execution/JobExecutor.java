package edu.najah.cap.advance.assignments.assignment1.execution;
import edu.najah.cap.advance.assignments.assignment1.Job;
import edu.najah.cap.advance.assignments.assignment1.connection.DbConnection;
import edu.najah.cap.advance.assignments.assignment1.strategy.JobStrategy;
import edu.najah.cap.advance.assignments.assignment1.strategy.JobStrategyFactory;

public class JobExecutor {

    private final JobStrategyFactory strategyFactory = new JobStrategyFactory();

    public void executeInternal(Job job, DbConnection connection) {
        JobStrategy strategy = strategyFactory.getStrategy(job.getType());
        strategy.execute(job, connection);
    }
}