package stepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseClass {

    @Before
    public void setUp() {
        initDriver();   // start browser
    }

    @After
    public void tearDown() {
        closeDriver();  // quit browser
    }
}
