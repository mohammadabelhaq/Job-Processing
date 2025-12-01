package edu.najah.cap.advance.assignments.assignment1.execution;
import edu.najah.cap.advance.assignments.assignment1.Job;
import edu.najah.cap.advance.assignments.assignment1.connection.ConnectionPool;
import edu.najah.cap.advance.assignments.assignment1.connection.DbConnection;
import edu.najah.cap.advance.assignments.assignment1.security.PermissionService;

public class JobExecutorProxy {

    private final JobExecutor realExecutor;
    private final PermissionService permissionService;
    private final ConnectionPool pool = ConnectionPool.getInstance();

    public JobExecutorProxy(JobExecutor realExecutor, PermissionService permissionService) {
        this.realExecutor = realExecutor;
        this.permissionService = permissionService;
    }

    public void execute(Job job, String userId) {
        if (!permissionService.canExecute(userId, job.getId())) {
            System.out.println("User " + userId + " is not allowed to execute job " + job.getId());
            return;
        }

        long start = System.currentTimeMillis();
        DbConnection connection = null;
        try {
            connection = pool.acquire();
            System.out.println("Starting job " + job.getId() + " using connection " + connection);
            realExecutor.executeInternal(job, connection);
            long end = System.currentTimeMillis();
            System.out.println("Finished job " + job.getId() + " in " + (end - start) + " ms");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Job execution interrupted: " + job.getId());
        } finally {
            if (connection != null) {
                pool.release(connection);
            }
        }
    }
}