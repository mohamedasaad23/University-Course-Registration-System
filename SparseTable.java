public class SparseTable {
    private DoublyLinkedList<StudentInf> student;
    private DoublyLinkedList<CourseInf> course;
    private DoublyLinkedList<DoublyLinkedList<CourseInf>> enrolledCourses;
    private DoublyLinkedList<DoublyLinkedList<StudentInf>> enrolledStudents;
    private Stack<Action> undoStack;
    private Stack<Action> redoStack;
    private static final int MAX_COURSES_PER_STUDENT = 7;
    private static final int MAX_STUDENTS_PER_COURSE = 30;

    private static class StudentInf {
        String name;
        int id;
        double gpa;

        public StudentInf(String name, int id, double gpa) {
            this.name = name;
            this.id = id;
            this.gpa = gpa;
        }

        @Override
        public String toString() {
            return "Name: " + name + ", ID: " + id + ", GPA: " + gpa;
        }
    }

    private static class CourseInf {
        String name;
        int id;

        public CourseInf(String name, int id) {
            this.name = name;
            this.id = id;
        }

        @Override
        public String toString() {
            return "Name: " + name + ", ID: " + id;
        }
    }

    private static class Action {
        String actionType;
        int studentID;
        int courseID;

        public Action(String actionType, int studentID, int courseID) {
            this.actionType = actionType;
            this.studentID = studentID;
            this.courseID = courseID;
        }
    }

    public SparseTable() {
        student = new DoublyLinkedList<>();
        course = new DoublyLinkedList<>();
        enrolledCourses = new DoublyLinkedList<>();
        enrolledStudents = new DoublyLinkedList<>();
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    public void addStudent(String name, int id, double gpa) {
        if (findStudentIndex(id) == -1) {
            if (gpa >= 0 && gpa<= 4) {
                student.addTail(new StudentInf(name, id, gpa));
                enrolledCourses.addTail(new DoublyLinkedList<>());
            } else
                System.out.println("Please, Enter valid GPA.");
        } else
            System.out.println("Student with this ID " + id + " already exists.");
    }

    public void addCourse(String name, int id) {
        if (findCourseIndex(id) == -1) {
            course.addTail(new CourseInf(name, id));
            enrolledStudents.addTail(new DoublyLinkedList<>());
        } else
            System.out.println("Course with this ID " + id + " already exists.");
    }

    public void removeStudent(int studentID) {
        if (isStudentEmpty()) {
            System.out.println("Student list is currently empty.");
            return;
        }

        int studentIndex = findStudentIndex(studentID);
        if (studentIndex == -1) {
            System.out.println("Student with ID " + studentID + " not found.");
            return;
        }
        student.removeAt(studentIndex);
        enrolledCourses.removeAt(studentIndex);
        for (int i = 0; i < enrolledStudents.size(); i++) {
            for (int j = 0; j < enrolledStudents.getAt(i).size(); j++) {
                if (enrolledStudents.getAt(i).getAt(j).id == studentID) {
                    enrolledStudents.getAt(i).removeAt(j);
                    break;
                }
            }
        }
    }

    public void removeCourse(int courseID) {
        if (isCourseEmpty()) {
            System.out.println("Course list is currently empty.");
            return;
        }

        int courseIndex = findCourseIndex(courseID);
        if (courseIndex == -1) {
            System.out.println("Course with ID " + courseID + " not found.");
            return;
        }
        course.removeAt(courseIndex);
        enrolledStudents.removeAt(courseIndex);
        for (int i = 0; i < enrolledCourses.size(); i++) {
            for (int j = 0; j < enrolledCourses.getAt(i).size(); j++) {
                if (enrolledCourses.getAt(i).getAt(j).id == courseID) {
                    enrolledCourses.getAt(i).removeAt(j);
                    break;
                }
            }
        }
    }

    public void getLastStudentAdded() {
        if (isStudentEmpty())
            System.out.println("Student list is currently empty.");
        else
            System.out.print(student.getAt(student.size() - 1).toString());
    }

    public void getLastCourseAdded() {
        if (isCourseEmpty())
            System.out.println("Course list is currently empty.");
        else
            System.out.print(course.getAt(course.size() - 1).toString());
    }

    public void enrollStudent(int studentID, int courseID) {
        int studentIndex = findStudentIndex(studentID);
        int courseIndex = findCourseIndex(courseID);

        if (studentIndex == -1 || courseIndex == -1) {
            System.out.println("Student or Course not found.");
            return;
        }
        if (!isAlreadyEnrolled(studentID, courseID)) {
            if (enrolledCourses.getAt(studentIndex).size() < MAX_COURSES_PER_STUDENT && enrolledStudents.getAt(courseIndex).size() < MAX_STUDENTS_PER_COURSE) {
                StudentInf studentData = student.getAt(studentIndex);
                CourseInf courseData = course.getAt(courseIndex);

                enrolledCourses.getAt(studentIndex).addTail(courseData);
                enrolledStudents.getAt(courseIndex).addTail(studentData);

                undoStack.push(new Action("Enroll", studentID, courseID));
                redoStack.clear();
            } else
                System.out.println("Enrollment not allowed for this student or course.");
        } else
            System.out.println("Student with ID " + studentID + " is already enrolled in the course.");
    }

    public void removeEnrollment(int studentID, int courseID) {
        int studentIndex = findStudentIndex(studentID);
        int courseIndex = findCourseIndex(courseID);

        if (studentIndex == -1 || courseIndex == -1)
            System.out.println("Student or Course not found.");

        else {
            StudentInf studentData = student.getAt(studentIndex);
            CourseInf courseData = course.getAt(courseIndex);

            boolean courseRemoved = false;
            boolean studentRemoved = false;

            for (int i = 0; i < enrolledCourses.getAt(studentIndex).size(); i++) {
                if (enrolledCourses.getAt(studentIndex).getAt(i).id == courseData.id) {
                    enrolledCourses.getAt(studentIndex).removeAt(i);
                    courseRemoved = true;
                    break;
                }
            }
            for (int i = 0; i < enrolledStudents.getAt(courseIndex).size(); i++) {
                if (enrolledStudents.getAt(courseIndex).getAt(i).id == studentData.id) {
                    enrolledStudents.getAt(courseIndex).removeAt(i);
                    studentRemoved = true;
                    break;
                }
            }
            if (courseRemoved && studentRemoved) {
                System.out.println("Enrollment removed successfully.");

                undoStack.push(new Action("Remove", studentID, courseID));
                redoStack.clear();
            } else
                System.out.println("Enrollment not found or already removed.");
        }
    }

    public void listCoursesByStudent(int studentID) {
        int studentIndex = findStudentIndex(studentID);

        if (studentIndex == -1) {
            System.out.println("Student with ID " + studentID + " not found.");
            return;
        }
        for (int i = 0; i < enrolledCourses.getAt(studentIndex).size(); i++)
            System.out.println(enrolledCourses.getAt(studentIndex).getAt(i).toString());
    }

    public void listStudentsByCourse(int courseID) {
        int courseIndex = findCourseIndex(courseID);

        if (courseIndex == -1) {
            System.out.println("Course with ID " + courseID + " not found.");
            return;
        }
        for (int i = 0; i < enrolledStudents.getAt(courseIndex).size(); i++)
            System.out.println(enrolledStudents.getAt(courseIndex).getAt(i).toString());
    }

    public void sortStudentsByID(int courseID) {
        int courseIdx = findCourseIndex(courseID);
        if (courseIdx == -1) {
            System.out.println("Course with ID " + courseID + " not found.");
            return;
        }

        DoublyLinkedList<StudentInf> studentsInCourse = enrolledStudents.getAt(courseIdx);
        int totalStudents = studentsInCourse.size();

        if (totalStudents == 0) {
            System.out.println("No students are currently enrolled in this course.");
            return;
        }

        for (int i = 0; i < totalStudents - 1; i++) {
            for (int j = 0; j < totalStudents - i - 1; j++) {
                StudentInf student_1 = studentsInCourse.getAt(j);
                StudentInf student_2 = studentsInCourse.getAt(j + 1);

                if (student_1.id > student_2.id) {
                    studentsInCourse.removeAt(j + 1);
                    studentsInCourse.removeAt(j);
                    studentsInCourse.addAt(j, student_2);
                    studentsInCourse.addAt(j + 1, student_1);
                }
            }
        }
        System.out.println("Students enrolled in course ID : " + courseID + ", have been sorted by Student ID.");
    }

    public void sortCoursesByID(int studentID) {
        int studentIdx = findStudentIndex(studentID);
        if (studentIdx == -1) {
            System.out.println("Student with ID " + studentID + " not found.");
            return;
        }

        DoublyLinkedList<CourseInf> coursesOfStudent = enrolledCourses.getAt(studentIdx);
        int totalCourses = coursesOfStudent.size();

        if (totalCourses == 0) {
            System.out.println("No courses are currently enrolled for this student.");
            return;
        }

        for (int i = 0; i < totalCourses - 1; i++) {
            for (int j = 0; j < totalCourses - i - 1; j++) {
                CourseInf course_1 = coursesOfStudent.getAt(j);
                CourseInf course_2 = coursesOfStudent.getAt(j + 1);

                if (course_1.id > course_2.id) {
                    coursesOfStudent.removeAt(j + 1);
                    coursesOfStudent.removeAt(j);
                    coursesOfStudent.addAt(j, course_2);
                    coursesOfStudent.addAt(j + 1, course_1);
                }
            }
        }
        System.out.println("Courses enrolled by student ID : " + studentID + ", have been sorted by Course ID.");
    }

    public boolean isFullCourse(int courseID) {
        int courseIndex = findCourseIndex(courseID);
        if (courseIndex != -1)
            return enrolledStudents.getAt(courseIndex).size() <= MAX_STUDENTS_PER_COURSE && enrolledStudents.getAt(courseIndex).size() >= 20;
        return false;
    }

    public boolean isNormalStudent(int studentID) {
        int studentIndex = findStudentIndex(studentID);
        if (studentIndex != -1)
            return enrolledCourses.getAt(studentIndex).size() <= MAX_COURSES_PER_STUDENT && enrolledCourses.getAt(studentIndex).size() >= 2;
        return false;
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing exists to undo.");
            return;
        }

        Action currentAction = undoStack.pop();

        if (currentAction.actionType.equals("Enroll")) {

            int studentIndex = findStudentIndex(currentAction.studentID);
            int courseIndex = findCourseIndex(currentAction.courseID);

            StudentInf studentData = student.getAt(studentIndex);
            CourseInf courseData = course.getAt(courseIndex);

            for (int i = 0; i < enrolledCourses.getAt(studentIndex).size(); i++) {
                if (enrolledCourses.getAt(studentIndex).getAt(i).id == courseData.id) {
                    enrolledCourses.getAt(studentIndex).removeAt(i);
                    break;
                }
            }
            for (int i = 0; i < enrolledStudents.getAt(courseIndex).size(); i++) {
                if (enrolledStudents.getAt(courseIndex).getAt(i).id == studentData.id) {
                    enrolledStudents.getAt(courseIndex).removeAt(i);
                    break;
                }
            }
            redoStack.push(new Action("Remove", currentAction.studentID, currentAction.courseID));
            System.out.println("Undo successful: Enrollment removed.");

        } else if (currentAction.actionType.equals("Remove")) {
            int studentIndex = findStudentIndex(currentAction.studentID);
            int courseIndex = findCourseIndex(currentAction.courseID);

            StudentInf studentData = student.getAt(studentIndex);
            CourseInf courseData = course.getAt(courseIndex);

            enrolledCourses.getAt(studentIndex).addTail(courseData);
            enrolledStudents.getAt(courseIndex).addTail(studentData);

            redoStack.push(new Action("Enroll", currentAction.studentID, currentAction.courseID));
            System.out.println("Undo successful: Enrollment saved.");
        }
    }

    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing exists to redo.");
            return;
        }

        Action currentAction = redoStack.pop();

        if (currentAction.actionType.equals("Enroll")) {
            int studentIndex = findStudentIndex(currentAction.studentID);
            int courseIndex = findCourseIndex(currentAction.courseID);

            StudentInf studentData = student.getAt(studentIndex);
            CourseInf courseData = course.getAt(courseIndex);

            for (int i = 0; i < enrolledCourses.getAt(studentIndex).size(); i++) {
                if (enrolledCourses.getAt(studentIndex).getAt(i).id == courseData.id) {
                    enrolledCourses.getAt(studentIndex).removeAt(i);
                    break;
                }
            }
            for (int i = 0; i < enrolledStudents.getAt(courseIndex).size(); i++) {
                if (enrolledStudents.getAt(courseIndex).getAt(i).id == studentData.id) {
                    enrolledStudents.getAt(courseIndex).removeAt(i);
                    break;
                }
            }
            undoStack.push(new Action("Remove", currentAction.studentID, currentAction.courseID));
            System.out.println("Redo successful: Enrollment removed.");

        } else if (currentAction.actionType.equals("Remove")) {
            int studentIndex = findStudentIndex(currentAction.studentID);
            int courseIndex = findCourseIndex(currentAction.courseID);

            StudentInf studentData = student.getAt(studentIndex);
            CourseInf courseData = course.getAt(courseIndex);

            enrolledCourses.getAt(studentIndex).addTail(courseData);
            enrolledStudents.getAt(courseIndex).addTail(studentData);

            undoStack.push(new Action("Enroll", currentAction.studentID, currentAction.courseID));
            System.out.println("Redo successful: Enrollment saved.");
        }
    }

    public void printAllStudents() {
        for (int i = 0; i < student.size(); i++) {
            System.out.println(student.getAt(i));
        }
    }

    public void printAllCourses() {
        for (int i = 0; i < course.size(); i++) {
            System.out.println(course.getAt(i));
        }
    }

    private int findStudentIndex(int id) {
        for (int i = 0; i < student.size(); i++) {
            if (student.getAt(i).id == id)
                return i;
        }
        return -1;
    }

    private int findCourseIndex(int id) {
        for (int i = 0; i < course.size(); i++) {
            if (course.getAt(i).id == id)
                return i;
        }
        return -1;
    }

    private boolean isAlreadyEnrolled(int studentID, int courseID) {
        int studentIndex = findStudentIndex(studentID);
        for (int i = 0; i < enrolledCourses.getAt(studentIndex).size(); i++) {
            if (enrolledCourses.getAt(studentIndex).getAt(i).id == courseID)
                return true;
        }
        return false;
    }

    private boolean isStudentEmpty() {
        return student.size() == 0;
    }

    private boolean isCourseEmpty() {
        return course.size() == 0;
    }

}
