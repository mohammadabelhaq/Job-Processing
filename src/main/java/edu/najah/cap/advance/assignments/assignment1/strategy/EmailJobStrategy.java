package edu.najah.cap.advance.assignments.assignment1.strategy;
import edu.najah.cap.advance.assignments.assignment1.Job;
import edu.najah.cap.advance.assignments.assignment1.connection.DbConnection;

public class EmailJobStrategy implements JobStrategy {

    @Override
    public void execute(Job job, DbConnection connection) {
        System.out.println("Executing EMAIL job: " + job.getId());
        connection.execute("LOG EMAIL job " + job.getId());
    }
}