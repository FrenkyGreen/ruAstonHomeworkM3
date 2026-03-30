package Adapter;

public class OldStudent {

    private final String name;
    private int[] grades;

    public OldStudent(String name, int[] grades) {
        this.name = name;
        this.grades = grades;
    }

    public String getName() {
        return name;
    }

    public double calcAvg() {
        if (grades.length != 0) {
            int sum = 0;
            for (int g : grades) sum += g;
            return (double) sum / grades.length;
        } else {
            return -1;
        }

    }
}