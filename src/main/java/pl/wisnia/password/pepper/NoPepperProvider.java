package pl.wisnia.password.pepper;

import pl.wisnia.password.pepper.base.PepperProvider;

public class NoPepperProvider implements PepperProvider {
    @Override
    public String get() {
        return "";
    }
}
