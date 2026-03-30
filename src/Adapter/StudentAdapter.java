package Adapter;

public class StudentAdapter implements UniversityStudent {

    private OldStudent oldStudent;

    public StudentAdapter(OldStudent oldStudent) {
        this.oldStudent = oldStudent;
    }

    @Override
    public String getFullName() {
        return oldStudent.getName();
    }

    @Override
    public double getAverageGrade() {
        return oldStudent.calcAvg();
    }
}
