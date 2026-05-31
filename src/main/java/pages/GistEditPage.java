package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GistEditPage extends BasePage {

    public GistEditPage(WebDriver driver) {
        super(driver);
    }

    // 1. Locator Deskripsi Gist
    @FindBy(name = "gist[description]")
    private WebElement descriptionField;

    // 2. Locator Filename Gist
    @FindBy(css = "input[aria-label='Filename including extension…']")
    private WebElement filenameField;

    // 3. Locator Isi Konten Gist (Textarea)
    @FindBy(css = "div.CodeMirror-code, div.cm-content")
    private WebElement contentField;

    // 4. Locator Button Update
    @FindBy(xpath = "//button[contains(text(), 'Update')]")
    private WebElement updateGistButton;

    // ================= Aksi Pada Halaman =================

    public void updateDescription(String newDescription) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(descriptionField));

        descriptionField.clear();
        descriptionField.sendKeys(newDescription);
    }

    public void updateFilename(String newFilename) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        // Menunggu hingga input filename benar-benar siap berinteraksi
        wait.until(ExpectedConditions.elementToBeClickable(filenameField));

        filenameField.clear();
        filenameField.sendKeys(newFilename);
    }

    public void updateContent(String newContent) {
        contentField.click();

        // Menghapus konten lama secara bersih menggunakan shortcut keyboard
        contentField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        contentField.sendKeys(Keys.DELETE);

        // Mengisi konten baru
        contentField.sendKeys(newContent);
    }

    public void clickUpdateGist() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(updateGistButton));
        updateGistButton.click();
    }

    public void editPublicGist(String description, String filename, String content) {
        updateDescription(description);
        updateFilename(filename);
        updateContent(content);
        clickUpdateGist();
    }
}