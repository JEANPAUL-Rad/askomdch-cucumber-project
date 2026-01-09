package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private By usernamefield = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.name("login");

    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void getUsername(String name){
        driver.findElement(usernamefield).sendKeys(name);
    }
    public void getPassword(String password){
        driver.findElement(passwordField).sendKeys(password);
    }
    public DashboardPage clickLoginButton(){
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return new DashboardPage(driver);

    }

}
