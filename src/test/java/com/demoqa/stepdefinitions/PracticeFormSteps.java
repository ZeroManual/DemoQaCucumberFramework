package com.demoqa.stepdefinitions;

import com.demoqa.context.TestContext;
import com.demoqa.pages.PracticeFormPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Map;

public class PracticeFormSteps {
    private final TestContext context;
    private PracticeFormPage practiceFormPage;

    public PracticeFormSteps(TestContext context) {
        this.context = context;
    }

    @Given("user is on DemoQA practice form page")
    public void userIsOnDemoQaPracticeFormPage() {
        practiceFormPage = new PracticeFormPage();
        practiceFormPage.open();
    }

    @When("user submits student registration form")
    public void userSubmitsStudentRegistrationForm(DataTable dataTable) {
        Map<String, String> student = dataTable.asMaps().get(0);
        practiceFormPage.submitStudentRegistration(student);
        context.set("student", student);
        context.set("formTitle", practiceFormPage.getConfirmationTitle());
        context.set("formBody", practiceFormPage.getConfirmationBody());
    }

    @Then("student registration confirmation should be displayed")
    public void studentRegistrationConfirmationShouldBeDisplayed() {
        Map<String, String> student = context.get("student", Map.class);
        String title = context.get("formTitle", String.class);
        String body = context.get("formBody", String.class);

        Assert.assertEquals(title, "Thanks for submitting the form");
        Assert.assertTrue(body.contains(student.get("firstName") + " " + student.get("lastName")), "Student name missing in modal");
        Assert.assertTrue(body.contains(student.get("email")), "Student email missing in modal");
        Assert.assertTrue(body.contains(student.get("mobile")), "Student mobile missing in modal");
    }
}
