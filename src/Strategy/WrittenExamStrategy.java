package Strategy;

public class WrittenExamStrategy implements ExamStrategy{
    @Override
    public void passExam(String studentName) {
        System.out.println(studentName + " пишет ответ на билет");
    }
}
