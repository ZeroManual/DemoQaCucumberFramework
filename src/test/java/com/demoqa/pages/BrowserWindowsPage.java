package com.demoqa.pages;

import com.demoqa.utils.WaitUtils;
import org.openqa.selenium.By;

import java.util.Set;

public class BrowserWindowsPage extends BasePage {

    private final By newTabButton = By.id("tabButton");
    private final By sampleHeading = By.id("sampleHeading");

    public void open() {
        openPath("/browser-windows");
    }

    public String openNewTabAndGetHeading() {

        String parentWindow = driver.getWindowHandle();
        Set<String> existingWindows = driver.getWindowHandles();

        click(newTabButton);

        WaitUtils.getWait().until(webDriver ->
                webDriver.getWindowHandles().size() > existingWindows.size()
        );

        String childWindow = driver.getWindowHandles()
                .stream()
                .filter(window -> !existingWindows.contains(window))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("New tab was not opened"));

        driver.switchTo().window(childWindow);

        String heading = text(sampleHeading);

        driver.close();

        driver.switchTo().window(parentWindow);

        return heading;
    }
}