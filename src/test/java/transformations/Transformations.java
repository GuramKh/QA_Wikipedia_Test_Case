package transformations;

import constants.ToolsMenu;
import io.cucumber.java.ParameterType;

@SuppressWarnings("unused")
public class Transformations {

    @ParameterType("DOWNLOAD_AS_PDF")
    public ToolsMenu toolsMenu(String value) {
        return ToolsMenu.valueOf(value);
    }
}
