package pl.wisnia.password.hash;

import pl.wisnia.password.hash.base.HashStrategy;

public class NoHash implements HashStrategy {
    @Override
    public String hashPassword(String password, byte[] salt, String pepper) {
        return password;
    }
}
