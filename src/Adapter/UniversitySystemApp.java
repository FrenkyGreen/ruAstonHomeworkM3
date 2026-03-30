package Adapter;

public class UniversitySystemApp {
    public static void universitySystemApp() {

        OldStudent oldStudent =
                new OldStudent("Иван Иванов", new int[]{75, 89, 95});

        UniversityStudent adaptedStudent =
                new StudentAdapter(oldStudent);

        UniversitySystem.printStudentInfo(adaptedStudent);
    }
}
