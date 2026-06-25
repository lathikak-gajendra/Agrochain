package login;

import entity.User;

public class Authentication {

    public boolean authenticate(User user, String username, String password) {

        if (user == null) {
            return false;
        }

        return user.login(username, password);
    }
}