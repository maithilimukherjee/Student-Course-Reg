package CourseReg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RegSystem {

    private List<Student> students;
    private List<Course> courses;
    private Map<Student, List<Course>> registrations;

    public RegSystem() {
        students = new ArrayList<>();
        courses = new ArrayList<>();
        registrations = new HashMap<>();
    }

    public void addStudent(Student student) {
        students.add(student);
        registrations.put(student, new ArrayList<>());
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void registerStudentForCourse(Student student, Course course) {
        if (students.contains(student) && courses.contains(course)) {
            registrations.get(student).add(course);
        } else {
            System.out.println("Student or Course not found.");
        }
    }

    public List<Course> getCoursesForStudent(Student student) {
        return registrations.getOrDefault(student, Collections.emptyList());
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Course> getCourses() {
        return courses;
    }
    
    public void removeStudent(Student student) {
        if (students.contains(student)) {
            students.remove(student);
            registrations.remove(student);
        } else {
            System.out.println("Student not found.");
        }
    }

    public void removeCourse(Course course) {
        if (courses.contains(course)) {
            courses.remove(course);
            for (List<Course> courseList : registrations.values()) {
                courseList.remove(course);
            }
        } else {
            System.out.println("Course not found.");
        }
    }

    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null; // Student not found
    }
    public Course findCourseByCode(String courseCode) {
        for (Course course : courses) {
            if (course.getCourseCode().equals(courseCode)) {
                return course;
            }
        }
        return null; // Course not found
    }
}
