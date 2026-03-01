public class Main {

    public static void main(String[] args) {
        UserManage userManage = new UserManage();
        userManage.addUser(new User("Swati", "14"));
        userManage.addUser(new User("Sanjit", "15"));
        userManage.addUser(new User("Soma", "16"));
        userManage.addUser(new User("Chinki", "111"));

        MyIterator myIterator = userManage.getIterator();
        while (myIterator.hasNext()) {
            User user = (User) myIterator.next();
            System.out.println(user.getName());
        }
    }
}
