package com.example.springboot3playground.service;

public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(String firstName, String lastName) {
        StringBuilder login = new StringBuilder();
        login.append(firstName.replaceAll("\\s", "").toLowerCase().charAt(0));
        login.append(lastName.replaceAll("\\s", "").toLowerCase());
        return userRepository.createUser(login.toString());
    }

}

class UserRepository {
    public User createUser(String login) {
        return null; // on purpose (will be stubbed in the demos)
    }
}

class User {
    private String login;

    public User(String login) {
        this.login = login;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }
}