package pl.wisnia.user;

import java.util.Objects;

public record User(String username, String password, byte[] salt) {

    @Override
    public String toString() {
        return this.username() + " : " + this.password();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(username, user.username) && Objects.equals(password, user.password);
    }
}
