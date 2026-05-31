package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.GistDetailPage;
import pages.LoginPage;
import pages.MyGistsPage;

public class DeleteGistTest extends BaseTest {

    @Test
    public void deleteExistingGistTest() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();

        DashboardPage dashboardPage =
                new DashboardPage(driver);

        dashboardPage.openProfileMenu();
        dashboardPage.clickYourGists();

        MyGistsPage myGistsPage =
                new MyGistsPage(driver);

        myGistsPage.openLatestGist();

        GistDetailPage gistDetailPage =
                new GistDetailPage(driver);

        gistDetailPage.deleteGist();

        Assert.assertFalse(
                driver.getCurrentUrl().contains("/gist/"),
                "Gist was not deleted"
        );
    }
}