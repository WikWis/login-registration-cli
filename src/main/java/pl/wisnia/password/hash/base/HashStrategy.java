package pl.wisnia.password.hash.base;

public interface HashStrategy {
        String hashPassword(String password, byte[] salt, String pepper);
}
