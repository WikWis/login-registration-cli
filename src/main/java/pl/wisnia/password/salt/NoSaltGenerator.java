package pl.wisnia.password.salt;

import pl.wisnia.password.salt.base.SaltGenerator;

public class NoSaltGenerator implements SaltGenerator {
    @Override
    public byte[] generate() {
        return new byte[0];
    }
}