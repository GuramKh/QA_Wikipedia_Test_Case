package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.MainPage;

public class MainPageSteps {
    private final MainPage mainPage = new MainPage();

    @Then("The main page is displayed")
    public void verifyOnMainPage() {
        Assert.assertTrue(mainPage.state().waitForDisplayed());
    }

    @When("I input {string} in the search field")
    public void inputText(String text) {
        mainPage.inputText(text);
    }

    @When("I click the search button")
    public void clickSearchButton() {
        mainPage.clickSearchButton();
    }
}
