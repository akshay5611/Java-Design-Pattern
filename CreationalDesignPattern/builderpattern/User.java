package CreationalDesignPattern.builderpattern;

public class User {
    private String name;
    private String email;
    private String phone;
    public User(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.phone = builder.phone;
    }
    public String getName() {
        return name;

}
    public static class Builder {
        private String name;       //mandatory filed
        private String email;      //optional field
        private String phone;      //optional field

        public Builder email(String email) {
            this.email = email;
            return this;
        }
        public Builder(String name) {
            this.name = name;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}
