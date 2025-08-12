package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class DownloadPage extends Form {
    private final IButton downloadButton = getElementFactory().getButton(By.xpath("//button[@type='submit']"), "Download Button");
    private final ILabel fileNameText = getElementFactory().getLabel(By.xpath("//div[@class='mw-electronpdfservice-selection-label-desc']"), "PDF File Name Text");

    public DownloadPage() {
        super(By.xpath("//div[@class='mw-electronpdfservice-selection-body']"), "Download Page");
    }

    @Step("Click on the download button")
    public void clickDownloadButton() {
        downloadButton.click();
    }

    @Step("The file is downloaded successfully")
    public String getFileName() {
        return fileNameText.getText();
    }
}
