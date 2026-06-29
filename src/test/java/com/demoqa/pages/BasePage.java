package com.demoqa.pages;

import com.demoqa.factory.DriverFactory;
import com.demoqa.utils.ConfigReader;
import com.demoqa.utils.JavaScriptUtils;
import com.demoqa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final String baseUrl;

    protected BasePage() {
        this.driver = DriverFactory.getDriver();
        this.baseUrl = ConfigReader.get("baseUrl");
    }

    protected void openPath(String path) {
        driver.get(baseUrl + path);
        cleanDemoQaPage();
    }

    protected WebElement visible(By locator) {
        return WaitUtils.visible(locator);
    }

    protected WebElement clickable(By locator) {
        return WaitUtils.clickable(locator);
    }

    protected void click(By locator) {
        WebElement element = clickable(locator);
        JavaScriptUtils.scrollIntoView(element);
        element.click();
    }

    protected void jsClick(By locator) {
        WebElement element = visible(locator);
        JavaScriptUtils.scrollIntoView(element);
        JavaScriptUtils.click(element);
    }

    protected void type(By locator, String value) {
        WebElement element = visible(locator);
        JavaScriptUtils.scrollIntoView(element);
        element.clear();
        element.sendKeys(value);
    }

    protected String text(By locator) {
        return visible(locator).getText().trim();
    }

    protected void cleanDemoQaPage() {
        if (ConfigReader.getBoolean("demoqa.removeAds")) {
            JavaScriptUtils.removeDemoQaAdsAndFooter();
        }
    }
}
