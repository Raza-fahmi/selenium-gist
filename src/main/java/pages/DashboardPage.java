package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage extends BasePage {

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "gists-header-new-gist")
    private WebElement createGistButton;

    @FindBy(css = "button[aria-label='View profile and more']")
    private WebElement profileAvatar;

    @FindBy(xpath = "//a[.//span[normalize-space()='Your gists']]")
    private WebElement yourGistsMenu;

    @FindBy(xpath = "//h1[contains(.,'Discover gists')]")
    private WebElement discoverGistsTitle;

    public boolean isDashboardDisplayed() {
        return discoverGistsTitle.isDisplayed();
    }

    public void clickCreateGist() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(createGistButton));

        createGistButton.click();
    }

    public void openProfileMenu() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(profileAvatar));

        profileAvatar.click();
    }

    public void clickYourGists() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(yourGistsMenu));
        yourGistsMenu.click();
    }
}