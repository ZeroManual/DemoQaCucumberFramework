package com.demoqa.stepdefinitions;

import com.demoqa.context.TestContext;
import com.demoqa.pages.BrowserWindowsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class BrowserWindowsSteps {
    private final TestContext context;
    private BrowserWindowsPage browserWindowsPage;

    public BrowserWindowsSteps(TestContext context) {
        this.context = context;
    }

    @Given("user is on DemoQA browser windows page")
    public void userIsOnDemoQaBrowserWindowsPage() {
        browserWindowsPage = new BrowserWindowsPage();
        browserWindowsPage.open();
    }

    @When("user opens a new tab and reads sample heading")
    public void userOpensANewTabAndReadsSampleHeading() {
        context.set("newTabHeading", browserWindowsPage.openNewTabAndGetHeading());
    }

    @Then("new tab heading should be {string}")
    public void newTabHeadingShouldBe(String expectedHeading) {
        Assert.assertEquals(context.get("newTabHeading", String.class), expectedHeading);
    }
}
