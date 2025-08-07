package CourseReg;

public class Main {
    public static void main(String[] args) {
        RegSystem regSystem = new RegSystem();

        // Create students
        Student s1 = new Student("Alice", 1, "alice@email.com", 1234567890L);
        Student s2 = new Student("Bob", 2, "bob@email.com", 9876543210L);

        // Create courses
        Course c1 = new Course("Mathematics", "MATH101", 3);
        Course c2 = new Course("Physics", "PHYS101", 4);

        // Add students and courses
        regSystem.addStudent(s1);
        regSystem.addStudent(s2);
        regSystem.addCourse(c1);
        regSystem.addCourse(c2);

        // Register students for courses
        regSystem.registerStudentForCourse(s1, c1);
        regSystem.registerStudentForCourse(s2, c2);

        // Print courses for Alice
        System.out.println("Courses for Alice:");
        for (Course c : regSystem.getCoursesForStudent(s1)) {
            System.out.println(c.getCourseName());
        }
    }
}