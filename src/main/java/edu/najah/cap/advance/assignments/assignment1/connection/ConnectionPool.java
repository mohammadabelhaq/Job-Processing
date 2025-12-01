package edu.najah.cap.advance.assignments.assignment1.connection;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public class ConnectionPool {

    private static final int MAX_CONNECTIONS = 10;
    private final Queue<DbConnection> available = new ArrayDeque<>();
    private final Set<DbConnection> inUse = new HashSet<>();
    private static final ConnectionPool INSTANCE = new ConnectionPool();
    private ConnectionPool() {
        for (int i = 0; i < MAX_CONNECTIONS; i++) {
            available.add(new SimpleDbConnection("conn-" + i));
        }
    }

    public static ConnectionPool getInstance() {
        return INSTANCE;
    }

    public synchronized DbConnection acquire() throws InterruptedException {
        while (available.isEmpty()) {
            wait();
        }
        DbConnection connection = available.remove();
        inUse.add(connection);
        return connection;
    }

    public synchronized void release(DbConnection connection) {
        if (connection == null || !inUse.remove(connection)) {
            return;
        }
        available.add(connection);
        notifyAll();
    }

    public synchronized int getAvailableCount() {
        return available.size();
    }

    public synchronized int getInUseCount() {
        return inUse.size();
    }
}