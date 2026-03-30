package BuilderEx;

public class UserApp {
    public static void userApp(){
        User user = new User.Builder()
                .setFirstNameName("Константин")
                .setSecondName("Игрушин")
                .setGroup("Aston-96")
                .setAge(24)
                .build();

        System.out.println(user.toString());
    }
}
