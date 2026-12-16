import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<Student> students = new ArrayList<>();
    private static ArrayList<Company> companies = new ArrayList<>();
    private static ArrayList<Job> jobs = new ArrayList<>();
    private static ArrayList<Application> applications = new ArrayList<>();

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
students = FileManager.loadStudents();
    companies = FileManager.loadCompanies();
    jobs = FileManager.loadJobs();
    applications = FileManager.loadApplications();

    System.out.println("Previous records loaded successfully!");


        int choice;

        do {
            System.out.println("\n===== STUDENT PLACEMENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Company");
            System.out.println("4. View Companies");
            System.out.println("5. Add Job");
            System.out.println("6. View Jobs");
            System.out.println("7. Check Student Eligibility");
            System.out.println("8. Apply for Job");
            System.out.println("9. View Applications");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> registerStudent();
                case 2 -> viewStudents();
                case 3 -> addCompany();
                case 4 -> viewCompanies();
                case 5 -> addJob();
                case 6 -> viewJobs();
                case 7 -> checkEligibility();
                case 8 -> applyForJob();
                case 9 -> viewApplications();
                case 10 -> {
                  FileManager.saveStudents(students);
    FileManager.saveCompanies(companies);
    FileManager.saveJobs(jobs);
    FileManager.saveApplications(applications);
    System.out.println("Thank you for using the system!");
              }
                default -> System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 10);

        sc.close();
    }

    
private static void registerStudent() {
    System.out.print("Enter Student ID: ");
    String id = sc.nextLine().trim();

    if (id.isEmpty()) {
        System.out.println("Student ID cannot be empty!");
        return;
    }

    for (Student student : students) {
        if (student.getStudentId().equalsIgnoreCase(id)) {
            System.out.println("Student ID already exists!");
            return;
        }
    }

    System.out.print("Enter Name: ");
    String name = sc.nextLine().trim();

    if (name.isEmpty()) {
        System.out.println("Name cannot be empty!");
        return;
    }

    System.out.print("Enter Branch: ");
    String branch = sc.nextLine().trim();

    if (branch.isEmpty()) {
        System.out.println("Branch cannot be empty!");
        return;
    }

    System.out.print("Enter CGPA: ");

    if (!sc.hasNextDouble()) {
        System.out.println("Invalid CGPA! Enter a number.");
        sc.nextLine();
        return;
    }

    double cgpa = sc.nextDouble();
    sc.nextLine();

    if (cgpa < 0 || cgpa > 10) {
        System.out.println("CGPA must be between 0 and 10!");
        return;
    }

    students.add(new Student(id, name, branch, cgpa));

    System.out.println("Student registered successfully!");
}

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        for (Student student : students) {
            student.displayStudent();
            System.out.println("--------------------");
        }
    }

    private static void addCompany() {
        System.out.print("Enter Company ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Company Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Job Role: ");
        String role = sc.nextLine();

        System.out.print("Enter Minimum CGPA: ");
        double cgpa = sc.nextDouble();
        sc.nextLine();

        companies.add(new Company(id, name, role, cgpa));
        System.out.println("Company added successfully!");
    }

    private static void viewCompanies() {
        if (companies.isEmpty()) {
            System.out.println("No companies available.");
            return;
        }

        for (Company company : companies) {
            company.displayCompany();
            System.out.println("--------------------");
        }
    }

    private static void addJob() {
        System.out.print("Enter Job ID: ");
        String jobId = sc.nextLine();

        System.out.print("Enter Company ID: ");
        String companyId = sc.nextLine();

        boolean companyExists = false;

        for (Company company : companies) {
            if (company.getCompanyId().equalsIgnoreCase(companyId)) {
                companyExists = true;
                break;
            }
        }

        if (!companyExists) {
            System.out.println("Company not found. Add the company first.");
            return;
        }

        System.out.print("Enter Job Role: ");
        String role = sc.nextLine();

        System.out.print("Enter Minimum CGPA: ");
        double cgpa = sc.nextDouble();

        System.out.print("Enter Vacancies: ");
        int vacancies = sc.nextInt();
        sc.nextLine();

        jobs.add(new Job(jobId, companyId, role, cgpa, vacancies));
        System.out.println("Job added successfully!");
    }

    private static void viewJobs() {
        if (jobs.isEmpty()) {
            System.out.println("No jobs available.");
            return;
        }

        for (Job job : jobs) {
            job.displayJob();
            System.out.println("--------------------");
        }
    }

    private static void checkEligibility() {
        System.out.print("Enter Student ID: ");
        String studentId = sc.nextLine();

        System.out.print("Enter Job ID: ");
        String jobId = sc.nextLine();

        Student selectedStudent = null;
        Job selectedJob = null;

        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId)) {
                selectedStudent = student;
                break;
            }
        }

        for (Job job : jobs) {
            if (job.getJobId().equalsIgnoreCase(jobId)) {
                selectedJob = job;
                break;
            }
        }

        if (selectedStudent == null || selectedJob == null) {
            System.out.println("Student or job not found.");
            return;
        }

        if (selectedStudent.getCgpa() >= selectedJob.getMinimumCgpa()) {
            System.out.println("Student is ELIGIBLE for this job!");
        } else {
            System.out.println("Student is NOT ELIGIBLE for this job.");
        }
    }

    private static void applyForJob() {
        System.out.print("Enter Application ID: ");
        String applicationId = sc.nextLine();

        System.out.print("Enter Student ID: ");
        String studentId = sc.nextLine();

        System.out.print("Enter Job ID: ");
        String jobId = sc.nextLine();

        Student selectedStudent = null;
        Job selectedJob = null;

        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId)) {
                selectedStudent = student;
                break;
            }
        }

        for (Job job : jobs) {
            if (job.getJobId().equalsIgnoreCase(jobId)) {
                selectedJob = job;
                break;
            }
        }

        if (selectedStudent == null || selectedJob == null) {
            System.out.println("Student or job not found.");
            return;
        }

        if (selectedStudent.getCgpa() < selectedJob.getMinimumCgpa()) {
            System.out.println("Student is not eligible. Application rejected.");
            return;
        }

        applications.add(new Application(applicationId, studentId, jobId));
        System.out.println("Application submitted successfully!");
    }

    private static void viewApplications() {
        if (applications.isEmpty()) {
            System.out.println("No applications found.");
            return;
        }

        for (Application application : applications) {
            application.displayApplication();
            System.out.println("--------------------");
        }
    }
}