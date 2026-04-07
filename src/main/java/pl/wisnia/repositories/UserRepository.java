package pl.wisnia.repositories;

import pl.wisnia.user.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {

    private final List<User> userList;

    public UserRepository() {
        this.userList = new ArrayList<>();
    }

    public void add(User user) {
        if (userList.stream().anyMatch(u -> u.username().equals(user.username()))) {
            throw new IllegalArgumentException("User already exists");
        }
        userList.add(user);
    }

    public Optional<User> findByUsername(String username) {
        return userList.stream()
                .filter(u -> u.username().equals(username))
                .findFirst();
    }

    public Optional<User> findLast() {
        if (userList.isEmpty()) return Optional.empty();
        return Optional.of(userList.getLast());
    }
}
