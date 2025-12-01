package edu.najah.cap.advance.assignments.assignment1.connection;

public class SimpleDbConnection implements DbConnection {

    private final String id;

    public SimpleDbConnection(String id) {
        this.id = id;
    }

    @Override
    public void execute(String query) {
        System.out.println("[" + id + "] Executing query: " + query);
    }

    @Override
    public void close() {}

    @Override
    public String toString() {
        return "SimpleDbConnection{id='" + id + "'}";
    }
}