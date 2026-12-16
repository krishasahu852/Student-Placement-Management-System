public class Student {
    private String studentId;
    private String name;
    private String branch;
    private double cgpa;

    public Student(String studentId, String name, String branch, double cgpa) {
        this.studentId = studentId;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void displayStudent() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
        System.out.println("CGPA: " + cgpa);
    }
}