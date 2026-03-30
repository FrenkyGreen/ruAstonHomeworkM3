package Proxy;

public class RealGradeService implements GradeService {

    @Override
    public void showGrades(String studentName, String requesterRole) {
        System.out.printf("Оценки студента %s: 75, 89, 95%n", studentName);
    }
}
