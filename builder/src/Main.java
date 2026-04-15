public class Main {
    public static void main(String[] args) {
        User user = User.builder()
                .name("Alex")
                .age(25)
                .build();

        user.print();
    }
}