package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GistDetailPage extends BasePage {

    public GistDetailPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//div[contains(@class,'note') and contains(.,'Created')]")
    private WebElement createdLabel;

    @FindBy(xpath = "//span[text()='Edit']")
    private WebElement editButton;

    @FindBy(xpath = "//span[@class='Button-label'][text()='Delete']")
    private WebElement deleteButton;

    @FindBy(name = "gist[description]")
    private WebElement descriptionField;

    @FindBy(name = "gist[contents][][name]")
    private WebElement filenameField;

    @FindBy(id = "code-editor")
    private WebElement codeEditor;

    @FindBy(xpath = "//button[normalize-space()='Update public gist']")
    private WebElement updatePublicGistButton;

    public boolean isGistCreated() {
        return createdLabel.isDisplayed();
    }

    // 1. KLIK EDIT (Berdiri Sendiri)
    public void clickEdit() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(editButton));
        editButton.click();
    }

    public String getGistDescription() {
        return descriptionField.getAttribute("value");
    }

    public String getFilename() {
        return filenameField.getAttribute("value");
    }

    // 2. UPDATE KONTEN (Berdiri Sendiri)
    public void updateContent(String newContent) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        // Pastikan editor sudah muncul dan bisa diklik setelah masuk mode edit
        wait.until(ExpectedConditions.elementToBeClickable(codeEditor));

        codeEditor.click();
        codeEditor.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        codeEditor.sendKeys(Keys.DELETE);
        codeEditor.sendKeys(newContent);
    }

    // 3. KLIK UPDATE BUTTON (Berdiri Sendiri)
    public void clickUpdateGist() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(updatePublicGistButton));
        updatePublicGistButton.click();
    }

    public void deleteGist() {
        // 1. Klik tombol delete terlebih dahulu
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(deleteButton));
        deleteButton.click();

        // 2. Tunggu sampai JavaScript Alert bawaan browser muncul di layar
        wait.until(ExpectedConditions.alertIsPresent());

        // 3. Alihkan fokus Selenium ke Alert tersebut
        Alert alert = driver.switchTo().alert();

        // (Opsional) Anda bisa memverifikasi teks di dalam popup jika ingin lebih ketat
        String alertText = alert.getText();
        System.out.println("Teks Alert: " + alertText);

        // 4. Klik "Oke" (Accept) untuk mengonfirmasi penghapusan
        alert.accept();
    }
}