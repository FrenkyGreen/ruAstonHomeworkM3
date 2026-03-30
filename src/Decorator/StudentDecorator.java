package Decorator;

public abstract class StudentDecorator implements Student {

    protected Student student;

    public StudentDecorator(Student student) {
        this.student = student;
    }

    @Override
    public String getDescription() {
        return student.getDescription();
    }

    @Override
    public int getCost() {
        return student.getCost();
    }
}
