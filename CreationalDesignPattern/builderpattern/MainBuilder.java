package CreationalDesignPattern.builderpattern;

public class MainBuilder {

    public static void main(String[] args) {
        User user = new User.Builder("word").build();
        String name = user.getName();
        System.out.println(name);


    }
}
