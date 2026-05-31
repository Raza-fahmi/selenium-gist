package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.GistDetailPage;
import pages.GistEditPage;  // Pastikan ini diimport
import pages.LoginPage;
import pages.MyGistsPage;

public class EditGistTest extends BaseTest {

    @Test
    public void editExistingGistTest() {

        // 1. Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();

        // 2. Pergi ke halaman "Your Gists" via Dashboard
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.openProfileMenu();
        dashboardPage.clickYourGists();

        // 3. Panggil MyGistsPage untuk mencari dan mengeklik Gist berdasarkan nama file
        MyGistsPage myGistsPage = new MyGistsPage(driver);
        Assert.assertTrue(myGistsPage.isGistListDisplayed(), "Daftar Gist tidak muncul atau kosong!");
        myGistsPage.openGistByFilename("test.txt");

        // 4. Proses Menuju Halaman Edit
        GistDetailPage gistDetailPage = new GistDetailPage(driver);
        gistDetailPage.clickEdit(); // Mengklik tombol edit untuk pindah halaman

        // Inisialisasi GistEditPage setelah halaman form terbuka
        GistEditPage gistEditPage = new GistEditPage(driver);

        // Eksekusi satu per satu sesuai kebutuhan Anda
        gistEditPage.updateDescription("Deskripsi Baru Setelah Diedit");
        gistEditPage.updateFilename("edit_sukses.txt");
        gistEditPage.updateContent("Ini adalah konten baru yang sudah diperbarui.");
        gistEditPage.clickUpdateGist(); // Menyimpan perubahan
    }
}