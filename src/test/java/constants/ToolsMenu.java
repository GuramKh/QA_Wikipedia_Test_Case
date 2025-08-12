package constants;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.openqa.selenium.By;

@Getter
@AllArgsConstructor
public enum ToolsMenu {
    DOWNLOAD_AS_PDF(By.id("coll-download-as-rl"));

    private final By locator;
}
