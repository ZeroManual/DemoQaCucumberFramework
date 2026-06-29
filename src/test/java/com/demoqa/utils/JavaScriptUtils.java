package com.demoqa.utils;

import com.demoqa.factory.DriverFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public final class JavaScriptUtils {
    private JavaScriptUtils() {
    }

    private static JavascriptExecutor js() {
        return (JavascriptExecutor) DriverFactory.getDriver();
    }

    public static void scrollIntoView(WebElement element) {
        js().executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", element);
    }

    public static void click(WebElement element) {
        js().executeScript("arguments[0].click();", element);
    }

    public static void removeDemoQaAdsAndFooter() {
        js().executeScript("""
            const selectors = ['#fixedban', 'footer', 'iframe[id^=google_ads]', 'div[id^=google_ads]', '.adsbygoogle'];
            selectors.forEach(selector => document.querySelectorAll(selector).forEach(element => element.remove()));
            document.body.style.paddingBottom = '0px';
            """);
    }
}
