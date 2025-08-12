package stepdefinitions;

import constants.ToolsMenu;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.ContentPage;

public class ContentPageSteps {
    private final ContentPage contentPage = new ContentPage();

    @Then("The article page for {string} is displayed")
    public void verifyPageTitle(String title) {
        Assert.assertTrue(contentPage.state().waitForDisplayed(), "Article page should be displayed.");
        Assert.assertEquals(contentPage.getArticleHeaderText(), title, "The article header text should match the expected title.");
    }

    @When("I click on the tools menu dropdown button")
    public void clickOnToolsMenuButton() {
        contentPage.clickToolsDropDownMenu();
    }

    @When("I click the {toolsMenu} option from the tools menu")
    public void clickToolsMenuOption(ToolsMenu option) {
        contentPage.clickToolsMenuOption(option);
    }
}
