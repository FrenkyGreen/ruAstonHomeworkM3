package Strategy;

public class Student {
    private String name;
    private ExamStrategy examStrategy;

    public Student(String name, ExamStrategy examStrategy) {
        this.name = name;
        this.examStrategy = examStrategy;
    }

    public void setExamStrategy(ExamStrategy examStrategy) {
        this.examStrategy = examStrategy;
    }

    public void passExam() {
        examStrategy.passExam(name);
    }
}
