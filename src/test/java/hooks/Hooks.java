package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import stepdefinitions.DownloadPageSteps;
import utils.EnvDataReader;

import java.io.File;

import static aquality.selenium.browser.AqualityServices.getBrowser;
import static io.qameta.allure.Allure.step;

public class Hooks {
    @Before
    public void setup() {
        step("Maximize browser window");
        getBrowser().maximize();
        step("Go to main page of URL");
        getBrowser().goTo(EnvDataReader.getEnvData().getHost());
    }

    @After
    public void teardown() {
        String downloadDir = null;
        String expectedFileName = DownloadPageSteps.getSavedFileName();

        if (getBrowser().getDriver().getSessionId() != null) {
            downloadDir = getBrowser().getDownloadDirectory();
            step("Close browser if open");
            getBrowser().quit();
        }

        step("Delete downloaded file if exists");
        if (downloadDir != null && expectedFileName != null) {
            File downloadedFile = new File(downloadDir + File.separator + expectedFileName);
            if (downloadedFile.exists()) {
                if (downloadedFile.delete()) {
                    System.out.println("File deleted successfully");
                } else {
                    System.out.println("Failed to delete file");
                }
            } else {
                System.out.println("File does not exist, no need to delete");
            }
        }
    }
}
