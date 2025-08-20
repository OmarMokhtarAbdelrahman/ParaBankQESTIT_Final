package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    protected WebDriver driver;

    public LoginPage(WebDriver driver){

        this.driver = driver;
    }


    By usernameBox = By.xpath("//input[@type = 'text']");
    By passwordBox = By.xpath("//input[@type = 'password']");
    By loginBtn = By.xpath("//input[@type = 'submit']");


    public LoginPage enterUsername(String username) {

        driver.findElement(usernameBox).sendKeys(username);
        return this;
    }

    public LoginPage enterPassword(String password){

        driver.findElement(passwordBox).sendKeys(password);
        return this;
    }

    public AccountPage clickLogin(){

        driver.findElement(loginBtn).click();
        return new AccountPage(driver);
    }
}
