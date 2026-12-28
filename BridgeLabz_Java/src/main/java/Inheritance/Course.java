
package Inheritance;

/*
 * Author: Shivangi Singh
 * Program: Course
 *
 * Explanation:
 * This program demonstrates multilevel inheritance in a course system.
 * Course is the superclass containing courseName and duration.
 * OnlineCourse extends Course and adds platform and isRecorded.
 * PaidOnlineCourse extends OnlineCourse and adds fee and discount.
 * Each subclass inherits the attributes and methods of its
 * parent class.
 * The displayCourseDetails() method displays all inherited
 * and subclass-specific information.
 */

class Course {

    // Declare common course attributes
    protected String courseName;
    protected int duration;

    // Create a constructor to initialize course details
    public Course(String courseName, int duration) {
        this.courseName = courseName;
        this.duration = duration;
    }

    // Display basic course details
    public void displayCourseDetails() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Duration: " + duration + " weeks");
    }
}

class OnlineCourse extends Course {

    // Declare online course-specific attributes
    protected String platform;
    protected boolean isRecorded;

    // Create a constructor to initialize online course details
    public OnlineCourse(String courseName, int duration,
                        String platform, boolean isRecorded) {
        super(courseName, duration);
        this.platform = platform;
        this.isRecorded = isRecorded;
    }

    // Display online course details
    @Override
    public void displayCourseDetails() {

        // Display superclass details
        super.displayCourseDetails();

        // Display online course details
        System.out.println("Platform: " + platform);
        System.out.println("Recorded: " + isRecorded);
    }
}

public class PaidOnlineCourse extends OnlineCourse {

    // Declare paid course-specific attributes
    private double fee;
    private double discount;

    // Create a constructor to initialize paid course details
    public PaidOnlineCourse(String courseName, int duration,
                            String platform, boolean isRecorded,
                            double fee, double discount) {
        super(courseName, duration, platform, isRecorded);
        this.fee = fee;
        this.discount = discount;
    }

    // Calculate final fee after discount
    public double calculateFinalFee() {
        return fee - (fee * discount / 100);
    }

    // Display complete paid course details
    @Override
    public void displayCourseDetails() {

        // Display inherited course information
        super.displayCourseDetails();

        // Display paid course information
        System.out.println("Original Fee: " + fee);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Final Fee: " + calculateFinalFee());
    }

    public static void main(String[] args) {

        // Create a PaidOnlineCourse object
        PaidOnlineCourse course = new PaidOnlineCourse(
                "Java Programming",
                12,
                "Udemy",
                true,
                5000,
                20
        );

        // Display complete course details
        course.displayCourseDetails();
    }
}

