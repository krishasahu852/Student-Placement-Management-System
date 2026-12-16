public class Company {
    private String companyId;
    private String companyName;
    private String jobRole;
    private double minimumCgpa;

    public Company(String companyId, String companyName,
                   String jobRole, double minimumCgpa) {
        this.companyId = companyId;
        this.companyName = companyName;
        this.jobRole = jobRole;
        this.minimumCgpa = minimumCgpa;
    }

    public String getCompanyId() {
        return companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getJobRole() {
        return jobRole;
    }

    public double getMinimumCgpa() {
        return minimumCgpa;
    }

    public void displayCompany() {
        System.out.println("Company ID: " + companyId);
        System.out.println("Company: " + companyName);
        System.out.println("Job Role: " + jobRole);
        System.out.println("Minimum CGPA: " + minimumCgpa);
    }
}