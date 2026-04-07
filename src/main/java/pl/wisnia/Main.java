package pl.wisnia;

import pl.wisnia.cli.UserConsoleInput;
import pl.wisnia.password.hash.MD5Hash;
import pl.wisnia.password.hash.MD5SaltHash;
import pl.wisnia.password.hash.MD5SaltPepperHash;
import pl.wisnia.password.hash.NoHash;
import pl.wisnia.password.pepper.NoPepperProvider;
import pl.wisnia.password.pepper.StaticPepperProvider;
import pl.wisnia.password.salt.NoSaltGenerator;
import pl.wisnia.password.salt.RandomSaltGenerator;
import pl.wisnia.repositories.UserRepository;
import pl.wisnia.services.UserService;

public class Main {
    public static void main(String[] args) {

        UserService noHashService = UserService.builder()
                .userRepository(new UserRepository())
                .hashStrategy(new NoHash())
                .saltGenerator(new NoSaltGenerator())
                .pepperProvider(new NoPepperProvider())
                .build();

        UserService MD5Service = UserService.builder()
                .userRepository(new UserRepository())
                .hashStrategy(new MD5Hash())
                .saltGenerator(new NoSaltGenerator())
                .pepperProvider(new NoPepperProvider())
                .build();

        UserService MD5SaltService = UserService.builder()
                .userRepository(new UserRepository())
                .hashStrategy(new MD5SaltHash())
                .saltGenerator(new RandomSaltGenerator())
                .pepperProvider(new NoPepperProvider())
                .build();

        UserService MD5SaltPepperService = UserService.builder()
                .userRepository(new UserRepository())
                .hashStrategy(new MD5SaltPepperHash())
                .saltGenerator(new RandomSaltGenerator())
                .pepperProvider(new StaticPepperProvider())
                .build();

        System.out.println("Rejestracja:");
        String userName = UserConsoleInput.getUserName();
        String unsecuredPassword = UserConsoleInput.getPassword();

        noHashService.register(userName, unsecuredPassword);
        MD5Service.register(userName, unsecuredPassword);
        MD5SaltService.register(userName, unsecuredPassword);
        MD5SaltPepperService.register(userName, unsecuredPassword);

        System.out.print("\n");
        printRow("No Hash", noHashService.getLastUser().toString());
        printRow("MD5 Hash", MD5Service.getLastUser().toString());
        printRow("MD5 + Salt Hash", MD5SaltService.getLastUser().toString());
        printRow("MD5 + Salt + Pepper Hash", MD5SaltPepperService.getLastUser().toString());

        System.out.println("\nLogowanie:");
        String loginUserName = UserConsoleInput.getUserName();
        String loginUnsecuredPassword = UserConsoleInput.getPassword();

        System.out.print("\n");
        printRow("No Hash", noHashService.login(loginUserName, loginUnsecuredPassword));
        printRow("MD5 Hash", MD5Service.login(loginUserName, loginUnsecuredPassword));
        printRow("MD5 + Salt Hash", MD5SaltService.login(loginUserName, loginUnsecuredPassword));
        printRow("MD5 + Salt + Pepper Hash", MD5SaltPepperService.login(loginUserName, loginUnsecuredPassword));
    }

    private static void printRow(String name, String password) {
        System.out.printf("%-30s | %s%n", name, password);
    }

    private static void printRow(String name, boolean result) {
        System.out.printf("%-30s | %s%n", name,
                result ? "Dostęp udzielony" : "Dostęp nieudzielony");
    }
}