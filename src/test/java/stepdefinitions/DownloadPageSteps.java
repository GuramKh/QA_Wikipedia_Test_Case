package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.Getter;
import org.testng.Assert;
import pages.DownloadPage;
import utils.WaitUtil;

import java.io.File;

import static aquality.selenium.browser.AqualityServices.getBrowser;

public class DownloadPageSteps {
    private final DownloadPage downloadPage = new DownloadPage();
    @Getter
    private static String savedFileName;

    @Then("The download file for {string} is displayed")
    public void verifyDownloadPage(String title) {
        Assert.assertTrue(downloadPage.state().waitForDisplayed(), "Download page should be displayed");
        String fileName = downloadPage.getFileName();
        Assert.assertEquals(fileName, title + ".pdf", "The file name should match the expected title.");
        savedFileName = fileName;
    }

    @When("I click on the download button")
    public void clickOnDownloadButton() {
        downloadPage.clickDownloadButton();
    }

    @Then("The file should be downloaded successfully")
    public void verifyFileDownloaded() {
        String expectedFileName = downloadPage.getFileName();
        String downloadDir = getBrowser().getDownloadDirectory();
        File downloadedFile = new File(downloadDir + File.separator + expectedFileName);

        boolean isFileDownloaded = WaitUtil.waitForFileToBeDownloaded(downloadedFile);
        Assert.assertTrue(isFileDownloaded, "File was not downloaded successfully.");
    }
}
