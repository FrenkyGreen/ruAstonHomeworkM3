package Strategy;

public class OnlineExamStrategy implements ExamStrategy{
    @Override
    public void passExam(String studentName) {
        System.out.println(studentName + " проходит онлайн тест");
    }
}
