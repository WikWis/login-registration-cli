package pl.wisnia.services;

import pl.wisnia.password.hash.base.HashStrategy;
import pl.wisnia.password.pepper.base.PepperProvider;
import pl.wisnia.password.salt.base.SaltGenerator;
import pl.wisnia.repositories.UserRepository;
import pl.wisnia.user.User;

import java.util.Optional;


public class UserService {

    private UserService(Builder builder) {
        this.userRepository = builder.userRepository;
        this.hashStrategy = builder.hashStrategy;
        this.saltGenerator = builder.saltGenerator;
        this.pepperProvider = builder.pepperProvider;
    }

    private final UserRepository userRepository;
    private final HashStrategy hashStrategy;
    private final SaltGenerator saltGenerator;
    private final PepperProvider pepperProvider;

    public void register(String userName, String unsecuredPassword) {
        Optional<User> fromRepo = userRepository.findByUsername(userName);
        if (fromRepo.isPresent())
            return;

        byte[] salt = saltGenerator.generate();
        String pepper = pepperProvider.get();
        String password = hashStrategy.hashPassword(unsecuredPassword, salt, pepper);

        userRepository.add(new User(userName, password, salt));
    }

    public boolean login(String userName, String unsecuredPassword) {
        Optional<User> fromRepo = userRepository.findByUsername(userName);
        if (fromRepo.isEmpty())
            return false;

        String pepper = pepperProvider.get();
        String password = hashStrategy.hashPassword(unsecuredPassword, fromRepo.get().salt(), pepper);

        return password.equals(fromRepo.get().password());
    }

    public Optional<User> getLastUser() {
        return this.userRepository.findLast();
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UserRepository userRepository;
        private HashStrategy hashStrategy;
        private SaltGenerator saltGenerator;
        private PepperProvider pepperProvider;

        public Builder userRepository(UserRepository userRepository) {
            this.userRepository = userRepository;
            return this;
        }

        public Builder hashStrategy(HashStrategy hashStrategy) {
            this.hashStrategy = hashStrategy;
            return this;
        }

        public Builder saltGenerator(SaltGenerator saltGenerator) {
            this.saltGenerator = saltGenerator;
            return this;
        }

        public Builder pepperProvider(PepperProvider pepperProvider) {
            this.pepperProvider = pepperProvider;
            return this;
        }

        public UserService build() {
            if (userRepository == null || hashStrategy == null ||
                    saltGenerator == null || pepperProvider == null) {
                throw new IllegalStateException("All fields must be set");
            }
            return new UserService(this);
        }
    }

}
