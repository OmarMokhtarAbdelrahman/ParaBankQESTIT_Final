package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage {

    private WebDriver driver;

    public AccountPage(WebDriver driver){
        this.driver = driver;
    }

    By openNewAccountLink = By.xpath("//div//ul//li//a[contains(text() , 'New Account')]");
    By logoutLink = By.xpath("//div//ul//li//a[contains(text() , 'Log Out')]");

    public CreateNewAccountPage goToCreateNewAccount(){

        driver.findElement(openNewAccountLink).click();
        return new CreateNewAccountPage(driver);
    }

    public void logout(){
        driver.findElement(logoutLink).click();
    }
}
