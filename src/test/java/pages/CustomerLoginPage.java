package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CustomerLoginPage {
    private WebDriver driver;
    private By yourNameDropdown = By.id("userSelect");
    private By loginBtn = By.xpath("//button[text()='Login']");

    public CustomerLoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectCustomer(String name) {
        System.out.println("Pilih nama customer: " + name);
        WebElement dropdown = driver.findElement(yourNameDropdown);
        dropdown.click();
        dropdown.findElement(By.xpath("//option[text()='" + name + "']")).click();
    }

    public void clickLogin() {
        System.out.println("Klik tombol Login");
        driver.findElement(loginBtn).click();
    }
}
