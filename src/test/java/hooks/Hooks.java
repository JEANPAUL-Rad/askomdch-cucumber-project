package hooks;

import context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hooks {
    private final TestContext context;
    public Hooks(TestContext context){
        this.context = context;
    }

    @Before

    public void setup(){
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://askomdch.com/");
        context.setDriver(driver);
    }


    @After
    public void trearDown(){
        //context.getDriver().quit();
    }


}
