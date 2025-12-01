package edu.najah.cap.advance.assignments.assignment1.security;

public interface PermissionService {
    boolean canExecute(String userId, String jobId);
}