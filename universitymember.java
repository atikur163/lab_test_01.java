import java.util.ArrayList;

// Abstract Class
abstract class UniversityMember {
    protected String memberId;
    protected String name;

    public UniversityMember(String memberId, String name) {
     this.memberId = memberId;
    this.name = name;
    }
    public void displayBasicInfo() {
    System.out.println("ID: " + memberId);
    System.out.println("Name: " + name);
    }

    public abstract void performDuty();
}

// Employee Class
class Employee extends UniversityMember {
    protected double salary;

    public Employee(String memberId, String name, double salary) {
        super(memberId, name);
        this.salary = salary;
    }
    public void showSalary() {
        System.out.println("Salary: $" + salary);
    }
    @Override
    public void performDuty() {
        System.out.println(name + " performs general employee duties.");
    }
}

// AcademicStaff Class
class AcademicStaff extends Employee {
    protected String department;

    public AcademicStaff(String memberId, String name,
                         double salary, String department) {
        super(memberId, name, salary);
        this.department = department;
    }

    public void teachCourse() {
        System.out.println(name + " teaches courses in " + department + ".");
    }

    @Override
    public void performDuty() {
        System.out.println(name + " performs academic responsibilities.");
    }
}

// Professor Class
class Professor extends AcademicStaff {
    private String researchArea;
    private int publications;

    public Professor(String memberId, String name,
                     double salary, String department,
                     String researchArea, int publications) {

        super(memberId, name, salary, department);
        this.researchArea = researchArea;
        this.publications = publications;
    }

    public void showResearchProfile() {
        System.out.println("Research Area: " + researchArea);
        System.out.println("Publications: " + publications);
    }

    @Override
    public void performDuty() {
        System.out.println(name + " conducts research and teaches students.");
    }
}

// Additional Subclass of Employee
class AdministrativeOfficer extends Employee {
    private String officeSection;

    public AdministrativeOfficer(String memberId,
                                 String name,
                                 double salary,
                                 String officeSection) {

        super(memberId, name, salary);
        this.officeSection = officeSection;
    }

    public void manageOfficeWork() {
        System.out.println(name + " manages " + officeSection + " office work.");
    }

    @Override
    public void performDuty() {
        System.out.println(name + " handles university administration.");
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        ArrayList<UniversityMember> members = new ArrayList<>();

        // Professor Objects
        members.add(new Professor(
                "IT24001",
                "Mr. Jhon",
                90000,
                "Computer Science",
                "Artificial Intelligence",
                45));

        members.add(new Professor(
                "IT24002",
                "Mr. Don",
                85000,
                "Software Engineering",
                "Cyber Security",
                30));

        // Administrative Officers
        members.add(new AdministrativeOfficer(
                "IT24003",
                "Mr. Pedri",
                50000,
                "Accounts"));

        members.add(new AdministrativeOfficer(
                "IT24004",
                "Mr. Julian",
                55000,
                "Administration"));

        members.add(new AdministrativeOfficer(
                "IT24005",
                "Mr. Benzema",
                60000,
                "Human Resources"));

        System.out.println("===== UNIVERSITY MEMBERS =====\n");

        // Dynamic Binding
        for (UniversityMember member : members) {
            member.displayBasicInfo();
            member.performDuty();
            System.out.println("----------------------");
        }

        System.out.println("\n..... PROFESSOR DETAILS (DOWNCASTING).....\n");

        // Safe Downcasting
        for (UniversityMember member : members) {
            if (member instanceof Professor) {
                Professor p = (Professor) member;

                p.displayBasicInfo();
                p.showResearchProfile();

                System.out.println("----------------------");
            }
        }
    }
}
