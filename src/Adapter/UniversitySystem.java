package Adapter;

public class UniversitySystem {

    public static void printStudentInfo(UniversityStudent student) {
        System.out.println(student.getFullName());
        System.out.println(student.getAverageGrade());
    }
}
