package org.kaesoron.model;

public class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean authenticate(String login, String pass) {
        return this.username.equals(login) && this.password.equals(pass);
    }
}
