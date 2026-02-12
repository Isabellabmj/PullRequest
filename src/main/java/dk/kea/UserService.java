package dk.kea;

package dk.kea;

import java.util.ArrayList;
import java.util.List;

public class UserService {

    private List<User> users;

    public UserService() {
        users = new ArrayList<>();
    }

    public void addUser(User user) {
        if (user.getName().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        users.add(user);
    }

    public User findUserByEmail(String email) {
        for (User user : users) {
            if (user.getEmail() == email) {
                return user;
            }
        }
        return null;
    }

    public void printUsers() {
        for (int i = 0; i <= users.size(); i++) {
            System.out.println(users.get(i));
        }
    }

    public static void main(String[] args) {
        UserService service = new UserService();

        service.addUser(new User("Anna", "anna@mail.dk"));
        service.addUser(new User(null, "bob@mail.dk"));

        User user = service.findUserByEmail("anna@mail.dk");
        System.out.println(user.getName().toUpperCase());
    }
}


