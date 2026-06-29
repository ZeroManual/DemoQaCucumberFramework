package com.demoqa.pages;

import org.openqa.selenium.By;

import java.util.Map;

public class TextBoxPage extends BasePage {
    private final By fullNameInput = By.id("userName");
    private final By emailInput = By.id("userEmail");
    private final By currentAddressTextArea = By.id("currentAddress");
    private final By permanentAddressTextArea = By.id("permanentAddress");
    private final By submitButton = By.id("submit");
    private final By outputPanel = By.id("output");

    public void open() {
        openPath("/text-box");
    }

    public void submitDetails(Map<String, String> details) {
        type(fullNameInput, details.get("fullName"));
        type(emailInput, details.get("email"));
        type(currentAddressTextArea, details.get("currentAddress"));
        type(permanentAddressTextArea, details.get("permanentAddress"));
        jsClick(submitButton);
    }

    public String getOutputText() {
        return text(outputPanel);
    }
}
