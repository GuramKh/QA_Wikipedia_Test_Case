package pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ITextBox;
import aquality.selenium.forms.Form;
import io.cucumber.java.StepDefinitionAnnotation;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class MainPage extends Form {
    private final ITextBox searchBox = getElementFactory().getTextBox(By.xpath("//input[@id='searchInput']"), "Search Input Field");
    private final IButton searchButton = getElementFactory().getButton(By.xpath("//button[@type='submit']"), "Search Button");

    public MainPage() {
        super(By.xpath("//div[@class='central-textlogo']"), "Main Page");
    }

    @Step("Input {0} in the search field")
    public void inputText(String text) {
        searchBox.clearAndType(text);
    }

    @Step("Click the search button")
    public void clickSearchButton() {
        searchButton.click();
    }
}
