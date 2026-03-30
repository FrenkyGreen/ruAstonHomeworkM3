package Strategy;

public class OralExamStrategy implements ExamStrategy {
    @Override
    public void passExam(String studentName) {
        System.out.println(studentName + " устно отвечает на билет");
    }
}
