package edu.najah.cap.advance.assignments.assignment1;
import edu.najah.cap.advance.assignments.assignment1.execution.JobExecutor;
import edu.najah.cap.advance.assignments.assignment1.execution.JobExecutorProxy;
import edu.najah.cap.advance.assignments.assignment1.prototype.EmailJobTemplate;
import edu.najah.cap.advance.assignments.assignment1.prototype.JobTemplateRegistry;
import edu.najah.cap.advance.assignments.assignment1.security.SimplePermissionService;
import java.util.HashMap;
import java.util.Map;

public class TaskMasterApp {

    public static void main(String[] args) {

        JobTemplateRegistry registry = new JobTemplateRegistry();

        EmailJobTemplate baseEmailTemplate =
                new EmailJobTemplate("Hello", "Welcome to TMPS!");
        baseEmailTemplate.getDefaultParams().put("from", "no-reply@tmps.com");

        registry.register("welcomeEmail", baseEmailTemplate);

        EmailJobTemplate emailTemplate =
                (EmailJobTemplate) registry.get("welcomeEmail");

        Map<String, Object> params = new HashMap<>(emailTemplate.getDefaultParams());
        params.put("to", "user@example.com");
        params.put("subject", emailTemplate.getDefaultSubject());
        params.put("body", emailTemplate.getDefaultBody());

        Job emailJob = new Job("job-1", JobType.EMAIL, params);

        JobExecutor executor = new JobExecutor();
        JobExecutorProxy proxy = new JobExecutorProxy(executor, new SimplePermissionService());

        proxy.execute(emailJob, "user-123");
    }
}