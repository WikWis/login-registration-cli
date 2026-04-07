package pl.wisnia.password.hash;

import com.password4j.Hash;
import com.password4j.MessageDigestFunction;
import com.password4j.Password;
import pl.wisnia.password.hash.base.HashStrategy;

public class MD5SaltPepperHash implements HashStrategy {
    @Override
    public String hashPassword(String password, byte[] salt, String pepper) {
        MessageDigestFunction md5 = MessageDigestFunction.getInstance("MD5");
        Hash hash = Password.hash(password)
                            .addSalt(salt)
                            .addPepper(pepper)
                            .with(md5);
        return hash.getResult();
    }
}
