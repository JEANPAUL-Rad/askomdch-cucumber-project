package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By par = By.xpath("//*[@id=\"post-1235\"]/div/div[2]/div/div[2]/div/p[1]");
     private By loginPar = By.xpath("//*[@id=\"post-1235\"]/div/div[2]/div/div[2]/div/p[2]");

    public DashboardPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getParagraph(){
        return driver.findElement(par).getText();
    }
    public String getLoginParagraph(){
        return driver.findElement(loginPar).getText();
    }

}
