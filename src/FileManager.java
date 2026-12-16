import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String DATA_FOLDER = "data/";

    public static void saveStudents(ArrayList<Student> students) {
        try (PrintWriter writer = new PrintWriter(DATA_FOLDER + "students.txt")) {
            for (Student s : students) {
                writer.println(
                    s.getStudentId() + "," +
                    s.getName() + "," +
                    s.getBranch() + "," +
                    s.getCgpa()
                );
            }
            System.out.println("Students saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    public static void saveCompanies(ArrayList<Company> companies) {
        try (PrintWriter writer = new PrintWriter(DATA_FOLDER + "companies.txt")) {
            for (Company c : companies) {
                writer.println(
                    c.getCompanyId() + "," +
                    c.getCompanyName() + "," +
                    c.getJobRole() + "," +
                    c.getMinimumCgpa()
                );
            }
            System.out.println("Companies saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving companies: " + e.getMessage());
        }
    }

    public static void saveJobs(ArrayList<Job> jobs) {
        try (PrintWriter writer = new PrintWriter(DATA_FOLDER + "jobs.txt")) {
            for (Job j : jobs) {
                writer.println(
                    j.getJobId() + "," +
                    j.getCompanyId() + "," +
                    j.getJobRole() + "," +
                    j.getMinimumCgpa() + "," +
                    j.getVacancies()
                );
            }
            System.out.println("Jobs saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving jobs: " + e.getMessage());
        }
    }

    public static void saveApplications(ArrayList<Application> applications) {
        try (PrintWriter writer = new PrintWriter(DATA_FOLDER + "applications.txt")) {
            for (Application a : applications) {
                writer.println(
                    a.getApplicationId() + "," +
                    a.getStudentId() + "," +
                    a.getJobId() + "," +
                    a.getStatus()
                );
            }
            System.out.println("Applications saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving applications: " + e.getMessage());
        }
    }
    public static ArrayList<Student> loadStudents() {
        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader reader =
             new BufferedReader(new FileReader(DATA_FOLDER + "students.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    students.add(new Student(
                        data[0], data[1], data[2],
                        Double.parseDouble(data[3])
                    ));
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No previous student records found.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading students: " + e.getMessage());
        }

        return students;
    }

    public static ArrayList<Company> loadCompanies() {
        ArrayList<Company> companies = new ArrayList<>();

        try (BufferedReader reader =
             new BufferedReader(new FileReader(DATA_FOLDER + "companies.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    companies.add(new Company(
                        data[0], data[1], data[2],
                        Double.parseDouble(data[3])
                    ));
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No previous company records found.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading companies: " + e.getMessage());
        }

        return companies;
    }

    public static ArrayList<Job> loadJobs() {
        ArrayList<Job> jobs = new ArrayList<>();

        try (BufferedReader reader =
             new BufferedReader(new FileReader(DATA_FOLDER + "jobs.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length == 5) {
                    jobs.add(new Job(
                        data[0], data[1], data[2],
                        Double.parseDouble(data[3]),
                        Integer.parseInt(data[4])
                    ));
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No previous job records found.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading jobs: " + e.getMessage());
        }

        return jobs;
    }

    public static ArrayList<Application> loadApplications() {
        ArrayList<Application> applications = new ArrayList<>();

        try (BufferedReader reader =
             new BufferedReader(new FileReader(DATA_FOLDER + "applications.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    Application application =
                        new Application(data[0], data[1], data[2]);

                    application.updateStatus(data[3]);
                    applications.add(application);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("No previous application records found.");
        } catch (IOException e) {
            System.out.println("Error loading applications: " + e.getMessage());
        }

        return applications;
    }
}