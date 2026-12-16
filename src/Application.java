public class Application {
    private String applicationId;
    private String studentId;
    private String jobId;
    private String status;

    public Application(String applicationId, String studentId,
                       String jobId) {
        this.applicationId = applicationId;
        this.studentId = studentId;
        this.jobId = jobId;
        this.status = "APPLIED";
    }

    public String getApplicationId() {
        return applicationId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getJobId() {
        return jobId;
    }

    public String getStatus() {
        return status;
    }

    public void updateStatus(String status) {
        this.status = status;
    }

    public void displayApplication() {
        System.out.println("Application ID: " + applicationId);
        System.out.println("Student ID: " + studentId);
        System.out.println("Job ID: " + jobId);
        System.out.println("Status: " + status);
    }
}