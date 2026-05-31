package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CreateGistPage;
import pages.DashboardPage;
import pages.GistDetailPage;
import pages.LoginPage;

public class CreateGistTest extends BaseTest {

    @Test
    public void createPublicGistTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();

        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickCreateGist();

        CreateGistPage createGistPage = new CreateGistPage(driver);

        createGistPage.createPublicGist(
                "Automation Test Description",
                "test.txt",
                "Hello World"
        );

        GistDetailPage gistDetailPage = new GistDetailPage(driver);

        Assert.assertTrue(
                gistDetailPage.isGistCreated(),
                "Gist was not created successfully"
        );
    }
}