package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CreateGistPage extends BasePage {

    public CreateGistPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(name = "gist[description]")
    private WebElement descriptionField;

    @FindBy(name = "gist[contents][][name]")
    private WebElement filenameField;

    @FindBy(css = ".CodeMirror-code")
    private WebElement codeMirrorEditor;

    @FindBy(css = "summary.select-menu-button")
    private WebElement gistTypeDropdown;

    @FindBy(id = "gist_public_1")
    private WebElement publicGistOption;

    @FindBy(xpath = "//button[normalize-space()='Create public gist']")
    private WebElement createPublicGistButton;

    public void enterDescription(String description) {
        descriptionField.clear();
        descriptionField.sendKeys(description);
    }

    public void enterFilename(String filename) {
        filenameField.clear();
        filenameField.sendKeys(filename);
    }

    public void enterContent(String content) {

        codeMirrorEditor.click();

        codeMirrorEditor.sendKeys(
                Keys.chord(Keys.CONTROL, "a"));

        codeMirrorEditor.sendKeys(Keys.DELETE);

        codeMirrorEditor.sendKeys(content);
    }

    public void selectPublicGist() {
        // 1. Klik dropdown utama untuk memunculkan pilihan
        gistTypeDropdown.click();

        // 2. Gunakan JavaScript untuk langsung klik opsi "Create public gist"
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", publicGistOption);
    }

    public void clickCreatePublicGist() {
        createPublicGistButton.click();
    }

    public void createPublicGist(
            String description,
            String filename,
            String content) {

        enterDescription(description);

        enterFilename(filename);

        enterContent(content);

        selectPublicGist();

        clickCreatePublicGist();
    }
}