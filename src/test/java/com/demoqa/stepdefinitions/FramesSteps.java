package com.demoqa.stepdefinitions;

import com.demoqa.context.TestContext;
import com.demoqa.pages.FramesPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class FramesSteps {
    private final TestContext context;
    private FramesPage framesPage;

    public FramesSteps(TestContext context) {
        this.context = context;
    }

    @Given("user is on DemoQA frames page")
    public void userIsOnDemoQaFramesPage() {
        framesPage = new FramesPage();
        framesPage.open();
    }

    @When("user reads heading from frame one")
    public void userReadsHeadingFromFrameOne() {
        context.set("frameOneHeading", framesPage.getHeadingFromFrameOne());
    }

    @When("user reads heading from frame two")
    public void userReadsHeadingFromFrameTwo() {
        context.set("frameTwoHeading", framesPage.getHeadingFromFrameTwo());
    }

    @Then("frame one heading should be {string}")
    public void frameOneHeadingShouldBe(String expectedHeading) {
        Assert.assertEquals(context.get("frameOneHeading", String.class), expectedHeading);
    }

    @Then("frame two heading should be {string}")
    public void frameTwoHeadingShouldBe(String expectedHeading) {
        Assert.assertEquals(context.get("frameTwoHeading", String.class), expectedHeading);
    }
}
