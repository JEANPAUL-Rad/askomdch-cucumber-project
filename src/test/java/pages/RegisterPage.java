package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By usernamefield = By.id("reg_username");
    private By emailField = By.id("reg_email");
    private By passwordField = By.id("reg_password");
    private By registerButton = By.name("register");

    public RegisterPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void getUsername(String name){
        driver.findElement(usernamefield).sendKeys(name);
    }
    public void getEmail(String email){
        driver.findElement(emailField).sendKeys(email);
    }
    public void getPassword(String password){
        driver.findElement(passwordField).sendKeys(password);
    }
    public DashboardPage clickRegisterButton(){
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
        return new DashboardPage(driver);

    }

}
