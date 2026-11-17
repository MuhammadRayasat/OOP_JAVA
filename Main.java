class Course {

    private String courseName;
    private String courseCode;
    private int maxSeats;
    private int enrolledStudents;


    static int totalCourses = 0;


    

    Course(String name, String code, int seats, int enrolled) {
        courseName = name;
        courseCode = code;
        maxSeats = seats;
        enrolledStudents = enrolled;
        totalCourses++;
    }

    void enrollStudent() {
        if (enrolledStudents < maxSeats){
            enrolledStudents++;
        } else {
            System.out.println("Course is full");
        }
    }


    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public int getMaxSeats() {
        return maxSeats;
    }

    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    void displayDetails() {
        System.out.println("\nCourse Name: " + getCourseName());
        System.out.println("Course Code: " + getCourseCode());
        System.out.println("Maximum Seats: " + getMaxSeats());
        System.out.println("Enrolled Students: " + getEnrolledStudents());
    }
}

public class Main {
    public static void main(String[] args) {

    
        Course s1 = new Course("Java", "101", 2, 0);
        Course s2 = new Course("Python", "102", 3, 1);
        Course s3 = new Course("Data Structures", "103", 1, 1);

        s1.enrollStudent();
        s1.enrollStudent();

        s2.enrollStudent(); 

        s2.enrollStudent();
        s2.enrollStudent(); // Fail to enroll, course is full
        s2.enrollStudent(); // Fail to enroll, course is full

        s3.enrollStudent(); // Fail to enroll, course is full


        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();


        System.out.println("\nTotal Courses Created: " + Course.totalCourses);
    }
}
