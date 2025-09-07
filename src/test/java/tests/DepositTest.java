package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.*;
import utils.DriverFactory;

public class DepositTest {
    WebDriver driver;
    HomePage homePage;
    CustomerLoginPage loginPage;
    AccountPage accountPage;

    @BeforeClass
    public void setUp() {
        System.out.println("=== Mulai Setup Test ===");
        driver = DriverFactory.getDriver();
        driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/");
        homePage = new HomePage(driver);
        loginPage = new CustomerLoginPage(driver);
        accountPage = new AccountPage(driver);
    }

    @Test
    public void testDeposit() {
        int depositAmount = 500;

        homePage.clickCustomerLogin();
        loginPage.selectCustomer("Harry Potter");
        loginPage.clickLogin();

        accountPage.goToDepositTab();
        accountPage.enterDepositAmount(depositAmount);
        accountPage.submitDeposit();

        System.out.println("Verifikasi pesan sukses deposit");
        String message = accountPage.getDepositMessage();
        Assert.assertEquals(message, "Deposit Successful");

        System.out.println("Verifikasi balance sesuai dengan deposit");
        int balance = accountPage.getBalance();
        Assert.assertEquals(balance, depositAmount);

        System.out.println("=== Test Selesai: Deposit berhasil ===");
    }

    @AfterClass
    public void tearDown() {
        System.out.println("=== Tutup Browser ===");
        DriverFactory.quitDriver();
    }
}
