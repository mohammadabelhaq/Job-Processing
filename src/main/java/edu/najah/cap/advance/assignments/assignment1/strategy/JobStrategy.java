package edu.najah.cap.advance.assignments.assignment1.strategy;
import edu.najah.cap.advance.assignments.assignment1.Job;
import edu.najah.cap.advance.assignments.assignment1.connection.DbConnection;

public interface JobStrategy {
    void execute(Job job, DbConnection connection);
}