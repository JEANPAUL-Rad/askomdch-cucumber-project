package context;

import org.openqa.selenium.WebDriver;
import pages.DashboardPage;

public class TestContext {

    private WebDriver driver;
    private DashboardPage dashboardPage;

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public DashboardPage getDashboardPage() {
        return dashboardPage;
    }

    public void setDashboardPage(DashboardPage dashboardPage) {
        this.dashboardPage = dashboardPage;
    }
}
