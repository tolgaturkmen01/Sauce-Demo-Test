package steps;

import io.cucumber.java.AfterStep;

public class Hooks {

    @AfterStep
    public void pauseAfterEachStep() {
        try {
            Thread.sleep(1500);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while waiting after step.", ex);
        }
    }
}
