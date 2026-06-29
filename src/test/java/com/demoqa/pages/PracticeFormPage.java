package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.nio.file.Path;
import java.util.Map;

public class PracticeFormPage extends BasePage {
    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.id("lastName");
    private final By emailInput = By.id("userEmail");
    private final By mobileInput = By.id("userNumber");
    private final By genderMaleRadio = By.xpath("//label[normalize-space()='Male']");
    private final By genderFemaleRadio = By.xpath("//label[normalize-space()='Female']");
    private final By genderOtherRadio = By.xpath("//label[normalize-space()='Other']");
    private final By dateOfBirthInput = By.id("dateOfBirthInput");
    private final By subjectsInput = By.id("subjectsInput");
    private final By hobbySports = By.xpath("//label[normalize-space()='Sports']");
    private final By hobbyReading = By.xpath("//label[normalize-space()='Reading']");
    private final By hobbyMusic = By.xpath("//label[normalize-space()='Music']");
    private final By uploadPictureInput = By.id("uploadPicture");
    private final By currentAddressTextArea = By.id("currentAddress");
    private final By stateDropdown = By.id("state");
    private final By stateInput = By.id("react-select-3-input");
    private final By cityDropdown = By.id("city");
    private final By cityInput = By.id("react-select-4-input");
    private final By submitButton = By.id("submit");
    private final By modalTitle = By.id("example-modal-sizes-title-lg");
    private final By modalBody = By.cssSelector("div.modal-body");
    private final By closeButton = By.id("closeLargeModal");

    public void open() {
        openPath("/automation-practice-form");
    }

    public void submitStudentRegistration(Map<String, String> student) {
        type(firstNameInput, student.get("firstName"));
        type(lastNameInput, student.get("lastName"));
        type(emailInput, student.get("email"));
        selectGender(student.get("gender"));
        type(mobileInput, student.get("mobile"));
        selectDateOfBirth(student.get("dateOfBirth"));
        addSubject(student.get("subject"));
        selectHobby(student.get("hobby"));
        uploadPicture(student.get("picture"));
        type(currentAddressTextArea, student.get("address"));
        selectStateAndCity(student.get("state"), student.get("city"));
        jsClick(submitButton);
    }

    public String getConfirmationTitle() {
        return text(modalTitle);
    }

    public String getConfirmationBody() {
        return text(modalBody);
    }

    public void closeConfirmationModal() {
        jsClick(closeButton);
    }

    private void selectGender(String gender) {
        By locator = switch (gender.toLowerCase()) {
            case "female" -> genderFemaleRadio;
            case "other" -> genderOtherRadio;
            default -> genderMaleRadio;
        };
        jsClick(locator);
    }

    private void selectDateOfBirth(String dateOfBirth) {
        // DemoQA date picker accepts direct text replacement when Control+A is used.
        WebElement dob = visible(dateOfBirthInput);
        dob.sendKeys(Keys.CONTROL, "a");
        dob.sendKeys(dateOfBirth);
        dob.sendKeys(Keys.ENTER);
    }

    private void addSubject(String subject) {
        WebElement subjectBox = visible(subjectsInput);
        subjectBox.sendKeys(subject);
        subjectBox.sendKeys(Keys.ENTER);
    }

    private void selectHobby(String hobby) {
        By locator = switch (hobby.toLowerCase()) {
            case "reading" -> hobbyReading;
            case "music" -> hobbyMusic;
            default -> hobbySports;
        };
        jsClick(locator);
    }

    private void uploadPicture(String pictureRelativePath) {
        if (pictureRelativePath == null || pictureRelativePath.isBlank()) {
            return;
        }
        Path absolutePath = Path.of(System.getProperty("user.dir"), pictureRelativePath);
        visible(uploadPictureInput).sendKeys(absolutePath.toString());
    }

    private void selectStateAndCity(String state, String city) {
        jsClick(stateDropdown);
        WebElement stateBox = visible(stateInput);
        stateBox.sendKeys(state);
        stateBox.sendKeys(Keys.ENTER);

        jsClick(cityDropdown);
        WebElement cityBox = visible(cityInput);
        cityBox.sendKeys(city);
        cityBox.sendKeys(Keys.ENTER);
    }
}
