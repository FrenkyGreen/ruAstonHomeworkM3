package Strategy;

public class StrategyApp {
    public static void strategyApp() {

        Student student = new Student(
                "Константин",
                new OralExamStrategy()
        );

        student.passExam();
        student.setExamStrategy(new OnlineExamStrategy());
        student.passExam();
    }
}
