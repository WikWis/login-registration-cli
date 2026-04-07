package pl.wisnia.password.pepper;

import pl.wisnia.password.pepper.base.PepperProvider;

public class StaticPepperProvider implements PepperProvider {
    @Override
    public String get() {
        return "pieprz";
    }
}
