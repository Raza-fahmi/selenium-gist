package pages;

import config.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(linkText = "Sign in")
    private WebElement signInButton;

    @FindBy(id = "login_field")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(name = "commit")
    private WebElement loginButton;

    public void login() {

        signInButton.click();

        usernameField.sendKeys(ConfigReader.getUsername());

        passwordField.sendKeys(ConfigReader.getPassword());

        loginButton.click();
    }
}