package com.demoqa.pages;

import com.demoqa.utils.WaitUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

public class AlertsPage extends BasePage {
    private final By normalAlertButton = By.id("alertButton");
    private final By timerAlertButton = By.id("timerAlertButton");
    private final By confirmButton = By.id("confirmButton");
    private final By confirmResult = By.id("confirmResult");
    private final By promptButton = By.id("promtButton");
    private final By promptResult = By.id("promptResult");

    public void open() {
        openPath("/alerts");
    }

    public String acceptNormalAlert() {
        click(normalAlertButton);
        Alert alert = WaitUtils.alertIsPresent();
        String text = alert.getText();
        alert.accept();
        return text;
    }

    public String acceptTimerAlert() {
        click(timerAlertButton);
        Alert alert = WaitUtils.alertIsPresent();
        String text = alert.getText();
        alert.accept();
        return text;
    }

    public String acceptConfirmAlert() {
        click(confirmButton);
        Alert alert = WaitUtils.alertIsPresent();
        alert.accept();
        return text(confirmResult);
    }

    public String sendPromptText(String value) {
        click(promptButton);
        Alert alert = WaitUtils.alertIsPresent();
        alert.sendKeys(value);
        alert.accept();
        return text(promptResult);
    }
}
