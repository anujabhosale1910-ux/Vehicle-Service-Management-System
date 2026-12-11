
package project;

import java.util.ArrayList;

public class UserService {

    private ArrayList<User> users = new ArrayList<>();

    public void addUser(User user) {

        for (User u : users) {

            if (u.getUserId() == user.getUserId()) {
                System.out.println("User ID already exists.");
                return;
            }
        }

        users.add(user);
        System.out.println("User added successfully.");
    }

    public void viewUsers() {

        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }

        for (User u : users) {
            u.displayUser();
            System.out.println("----------------------");
        }
    }

    public User searchUser(int userId) {

        for (User u : users) {

            if (u.getUserId() == userId) {
                return u;
            }
        }

        return null;
    }

    public void updateUser(int userId, String userName,
                           String mobileNumber, String address) {

        User u = searchUser(userId);

        if (u == null) {
            System.out.println("User not found.");
            return;
        }

        u.setUserName(userName);
        u.setMobileNumber(mobileNumber);
        u.setAddress(address);

        System.out.println("User updated successfully.");
    }

    public void deleteUser(int userId) {

        User u = searchUser(userId);

        if (u == null) {
            System.out.println("User not found.");
            return;
        }

        users.remove(u);
        System.out.println("User deleted successfully.");
    }
}
