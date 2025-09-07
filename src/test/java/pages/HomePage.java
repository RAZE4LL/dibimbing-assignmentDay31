package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;
    private By customerLoginBtn = By.xpath("//button[text()='Customer Login']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCustomerLogin() {
        System.out.println("Klik tombol Customer Login");
        driver.findElement(customerLoginBtn).click();
    }
}
