package com.demoqa.stepdefinitions;

import com.demoqa.context.TestContext;
import com.demoqa.pages.AlertsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class AlertsSteps {
    private final TestContext context;
    private AlertsPage alertsPage;

    public AlertsSteps(TestContext context) {
        this.context = context;
    }

    @Given("user is on DemoQA alerts page")
    public void userIsOnDemoQaAlertsPage() {
        alertsPage = new AlertsPage();
        alertsPage.open();
    }

    @When("user accepts the normal alert")
    public void userAcceptsTheNormalAlert() {
        context.set("alertText", alertsPage.acceptNormalAlert());
    }

    @When("user accepts the delayed alert")
    public void userAcceptsTheDelayedAlert() {
        context.set("delayedAlertText", alertsPage.acceptTimerAlert());
    }

    @When("user accepts the confirm alert")
    public void userAcceptsTheConfirmAlert() {
        context.set("confirmResult", alertsPage.acceptConfirmAlert());
    }

    @When("user submits prompt text {string}")
    public void userSubmitsPromptText(String promptText) {
        context.set("promptText", promptText);
        context.set("promptResult", alertsPage.sendPromptText(promptText));
    }

    @Then("normal alert should be handled successfully")
    public void normalAlertShouldBeHandledSuccessfully() {
        Assert.assertEquals(context.get("alertText", String.class), "You clicked a button");
    }

    @Then("delayed alert should be handled successfully")
    public void delayedAlertShouldBeHandledSuccessfully() {
        Assert.assertEquals(context.get("delayedAlertText", String.class), "This alert appeared after 5 seconds");
    }

    @Then("confirm alert result should show acceptance")
    public void confirmAlertResultShouldShowAcceptance() {
        Assert.assertEquals(context.get("confirmResult", String.class), "You selected Ok");
    }

    @Then("prompt result should contain submitted text")
    public void promptResultShouldContainSubmittedText() {
        String promptText = context.get("promptText", String.class);
        Assert.assertTrue(context.get("promptResult", String.class).contains(promptText));
    }
}
