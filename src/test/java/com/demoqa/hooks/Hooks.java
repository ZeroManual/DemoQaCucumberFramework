package com.demoqa.hooks;

import com.demoqa.factory.DriverFactory;
import com.demoqa.utils.ConfigReader;
import com.demoqa.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
    @Before(order = 0)
    public void setUp(Scenario scenario) {
        ConfigReader.initProperties();
        String browser = ConfigReader.get("browser");
        boolean headless = ConfigReader.getBoolean("headless");
        DriverFactory.initializeDriver(browser, headless);
    }

    @After(order = 1)
    public void attachFailureEvidence(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ScreenshotUtils.takeScreenshotAsBytes();
            scenario.attach(screenshot, "image/png", scenario.getName() + " failure screenshot");
            ScreenshotUtils.saveScreenshot(scenario.getName());
        }
    }

    @After(order = 0)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
