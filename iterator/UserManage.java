
import java.util.ArrayList;

public class UserManage {
    private ArrayList<User> userList = new ArrayList<>();

    public void addUser(User user) {
        userList.add(user);
    }

    public User getUser(int ind) {
        return userList.get(ind);
    }

    public MyIterator getIterator() {
        return new MyIteratorImpl(userList);
    }
}