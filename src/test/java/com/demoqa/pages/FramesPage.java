package com.demoqa.pages;

import org.openqa.selenium.By;

public class FramesPage extends BasePage {
    private final By sampleHeading = By.id("sampleHeading");

    public void open() {
        openPath("/frames");
    }

    public String getHeadingFromFrameOne() {
        driver.switchTo().frame("frame1");
        String heading = text(sampleHeading);
        driver.switchTo().defaultContent();
        return heading;
    }

    public String getHeadingFromFrameTwo() {
        driver.switchTo().frame("frame2");
        String heading = text(sampleHeading);
        driver.switchTo().defaultContent();
        return heading;
    }
}
