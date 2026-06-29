package com.demoqa.stepdefinitions;

import com.demoqa.context.TestContext;
import com.demoqa.pages.TextBoxPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Map;

public class TextBoxSteps {
    private final TestContext context;
    private TextBoxPage textBoxPage;

    public TextBoxSteps(TestContext context) {
        this.context = context;
    }

    @Given("user is on DemoQA text box page")
    public void userIsOnDemoQaTextBoxPage() {
        textBoxPage = new TextBoxPage();
        textBoxPage.open();
    }

    @When("user submits text box details")
    public void userSubmitsTextBoxDetails(DataTable dataTable) {
        Map<String, String> details = dataTable.asMaps().get(0);
        textBoxPage.submitDetails(details);
        context.set("textBoxDetails", details);
        context.set("textBoxOutput", textBoxPage.getOutputText());
    }

    @Then("submitted text box output should contain all entered details")
    public void submittedTextBoxOutputShouldContainAllEnteredDetails() {
        Map<String, String> details = context.get("textBoxDetails", Map.class);
        String output = context.get("textBoxOutput", String.class);
        Assert.assertTrue(output.contains(details.get("fullName")), "Full name was not displayed in output");
        Assert.assertTrue(output.contains(details.get("email")), "Email was not displayed in output");
        Assert.assertTrue(output.contains(details.get("currentAddress")), "Current address was not displayed in output");
        Assert.assertTrue(output.contains(details.get("permanentAddress")), "Permanent address was not displayed in output");
    }
}
