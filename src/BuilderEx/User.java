package BuilderEx;

public class User {
    private String firstName;
    private String secondName;
    private String group;
    private int age;

    private User(Builder builder) {
        this.firstName = builder.firstName;
        this.secondName = builder.secondName;
        this.group = builder.group;
        this.age = builder.age;
    }

    public static class Builder {
        private String firstName;
        private String secondName;
        private String group;
        private int age;

        public Builder setFirstNameName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder setSecondName(String secondName) {
            this.secondName = secondName;
            return this;
        }

        public Builder setGroup(String group) {
        this.group = group;
        return this;
        }

        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }

    @Override
    public String toString() {
        return String.format("Имя:%s %s\nВозраст: %d\nГруппа:%s", firstName, secondName, age, group);
    }
}

