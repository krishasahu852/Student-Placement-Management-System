public class Job {
    private String jobId;
    private String companyId;
    private String jobRole;
    private double minimumCgpa;
    private int vacancies;

    public Job(String jobId, String companyId, String jobRole,
               double minimumCgpa, int vacancies) {
        this.jobId = jobId;
        this.companyId = companyId;
        this.jobRole = jobRole;
        this.minimumCgpa = minimumCgpa;
        this.vacancies = vacancies;
    }

    public String getJobId() {
        return jobId;
    }

    public String getCompanyId() {
        return companyId;
    }

    public String getJobRole() {
        return jobRole;
    }

    public double getMinimumCgpa() {
        return minimumCgpa;
    }

    public int getVacancies() {
        return vacancies;
    }

    public void displayJob() {
        System.out.println("Job ID: " + jobId);
        System.out.println("Company ID: " + companyId);
        System.out.println("Role: " + jobRole);
        System.out.println("Minimum CGPA: " + minimumCgpa);
        System.out.println("Vacancies: " + vacancies);
    }
}