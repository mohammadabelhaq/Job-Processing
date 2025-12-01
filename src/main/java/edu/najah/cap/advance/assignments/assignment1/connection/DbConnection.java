package edu.najah.cap.advance.assignments.assignment1.connection;

public interface DbConnection {
    void execute(String query);
    void close();
}
