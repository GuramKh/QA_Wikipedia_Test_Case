package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.forms.Form;
import constants.ToolsMenu;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ContentPage extends Form {
    private final ILabel articleHeading = getElementFactory().getLabel(By.xpath("//h1[@id='firstHeading']"), "Article heading");
    private final IButton toolsDropDownMenu = getElementFactory().getButton(By.xpath("//div[@id='vector-page-tools-dropdown']"), "Drop Down Menu");

    public ContentPage() {
        super(By.xpath("//th[@class='infobox-above notheme']"), "Content Page");
    }

    @Step("Click on tools button to open the dropdown menu")
    public void clickToolsDropDownMenu() {
        toolsDropDownMenu.click();
    }

    @Step("Click the {0} option from the tools menu")
    public void clickToolsMenuOption(ToolsMenu option) {
        getElementFactory().getButton(option.getLocator(), option.name() + " option").click();
    }

    @Step("Get the article header text")
    public String getArticleHeaderText() {
        return articleHeading.getText();
    }
}
