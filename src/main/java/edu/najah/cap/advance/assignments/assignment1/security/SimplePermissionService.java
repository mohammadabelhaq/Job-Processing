package edu.najah.cap.advance.assignments.assignment1.security;

public class SimplePermissionService implements PermissionService {

    @Override
    public boolean canExecute(String userId, String jobId) {
        return true;
    }
}