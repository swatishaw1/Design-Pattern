public class Main {
    public static void main(String[] args) {
        User user = new User.UserBuilder()
                .setUserId("100")
                .setName("Swati Shaw")
                .setEmailId("swatishaw@gmail.com")
                .build();

        System.out.println(user);

        User user1 = User.builder()
                .setEmailId("emailId")
                .setName("name")
                .setUserId("userId")
                .build();
        System.out.println(user1);
    }
}
