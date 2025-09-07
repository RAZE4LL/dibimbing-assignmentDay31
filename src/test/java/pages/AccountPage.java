package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage {
    private WebDriver driver;
    private By depositTab = By.xpath("//button[@ng-class='btnClass2']");
    private By depositInput = By.xpath("//input[@ng-model='amount']");
    private By depositSubmitBtn = By.xpath("//button[text()='Deposit']");
    private By depositMessage = By.xpath("//span[@ng-show='message']");
    private By balanceText = By.xpath("//strong[2]");

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    public void goToDepositTab() {
        System.out.println("Klik menu Deposit");
        driver.findElement(depositTab).click();
    }

    public void enterDepositAmount(int amount) {
        System.out.println("Input jumlah deposit: " + amount);
        driver.findElement(depositInput).sendKeys(String.valueOf(amount));
    }

    public void submitDeposit() {
        System.out.println("Klik tombol Deposit submit");
        driver.findElement(depositSubmitBtn).click();
    }

    public String getDepositMessage() {
        return driver.findElement(depositMessage).getText();
    }

    public int getBalance() {
        return Integer.parseInt(driver.findElement(balanceText).getText());
    }
}
