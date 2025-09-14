import java.util.*;
public class UniversityCourseRegistration {
	public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        SparseTable table = new SparseTable();

        System.out.println("========== University Course Registration ==========");
        int choice, studentID, courseID;
        String name;

        do {
            System.out.println("\n1.  Add Student.");
            System.out.println("2.  Remove Student.");
            System.out.println("3.  Add Course.");
            System.out.println("4.  Remove Course.");
            System.out.println("5.  Get last Student Added.");
            System.out.println("6.  Get last Course Added.");
            System.out.println("7.  Enroll.");
            System.out.println("8.  Remove Enrollment.");
            System.out.println("9.  List Courses By Students.");
            System.out.println("10. List Students By Courses.");
            System.out.println("11. Sort Students By CourseID.");
            System.out.println("12. Sort Courses By StudentID.");
            System.out.println("13. Check if course is full.");
            System.out.println("14. Check if student is normal.");
            System.out.println("15. Print all Students.");
            System.out.println("16. Print all courses.");
            System.out.println("17. Undo.");
            System.out.println("18. Redo.");
            System.out.println("19. Exit.");
            System.out.print("->  ");

            choice = in.nextInt();
            in.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Student name: ");
                    name = in.nextLine();
                    System.out.print("Student ID: ");
                    studentID = in.nextInt();
                    System.out.print("Student GPA: ");
                    double gpa = in.nextDouble();
                    in.nextLine();
                    table.addStudent(name, studentID, gpa);
                    break;

                case 2:
                    System.out.print("Student ID: ");
                    studentID = in.nextInt();
                    in.nextLine();
                    table.removeStudent(studentID);
                    break;

                case 3:
                    System.out.print("Course Name: ");
                    name = in.nextLine();
                    System.out.print("Course ID: ");
                    courseID = in.nextInt();
                    in.nextLine();
                    table.addCourse(name, courseID);
                    break;

                case 4:
                    System.out.print("Course ID: ");
                    courseID = in.nextInt();
                    in.nextLine();
                    table.removeCourse(courseID);
                    break;

                case 5:
                    table.getLastStudentAdded();
                    break;

                case 6:
                    table.getLastCourseAdded();
                    break;

                case 7:
                    System.out.print("Student ID: ");
                    studentID = in.nextInt();
                    System.out.print("Course ID: ");
                    courseID = in.nextInt();
                    in.nextLine();
                    table.enrollStudent(studentID, courseID);
                    break;

                case 8:
                    System.out.print("Student ID: ");
                    studentID = in.nextInt();
                    System.out.print("Course ID: ");
                    courseID = in.nextInt();
                    in.nextLine();
                    table.removeEnrollment(studentID, courseID);
                    break;

                case 9:
                    System.out.print("Student ID: ");
                    studentID = in.nextInt();
                    in.nextLine();
                    table.listCoursesByStudent(studentID);
                    break;

                case 10:
                    System.out.print("Course ID: ");
                    courseID = in.nextInt();
                    in.nextLine();
                    table.listStudentsByCourse(courseID);
                    break;

                case 11:
                    System.out.print("Course ID: ");
                    courseID = in.nextInt();
                    in.nextLine();
                    table.sortStudentsByID(courseID);
                    break;

                case 12:
                    System.out.print("Student ID: ");
                    studentID = in.nextInt();
                    in.nextLine();
                    table.sortCoursesByID(studentID);
                    break;

                case 13:
                    System.out.print("Course ID: ");
                    courseID = in.nextInt();
                    in.nextLine();
                    if (!table.isFullCourse(courseID))
                        System.out.println("Course is not full.");
                    else
                        System.out.println("Course is full.");
                    break;

                case 14:
                    System.out.print("Student ID: ");
                    studentID = in.nextInt();
                    in.nextLine();
                    System.out.println(table.isNormalStudent(studentID));
                    break;

                case 15:
                    System.out.println("========== All Student ==========");
                    table.printAllStudents();
                    break;

                case 16:
                    System.out.println("========== All Courses ==========");
                    table.printAllCourses();
                    break;

                case 17:
                    table.undo();
                    break;

                case 18:
                    table.redo();
                    break;

                case 19:
                    System.out.println("Thanks for you.");
                    break;

                default:
                    System.out.println("Invalid Input, please try again.");
            }

        } while (choice != 19);
    }
}
