package pl.wisnia.password.salt;

import pl.wisnia.password.salt.base.SaltGenerator;

public class RandomSaltGenerator implements SaltGenerator {
    @Override
    public byte[] generate() {
        return com.password4j.SaltGenerator.generate();
    }
}
