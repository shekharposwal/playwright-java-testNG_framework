package base;

import Utils.ConfigReader;
import Utils.DriverFactory;
import com.microsoft.playwright.*;
import org.testng.annotations.*;
import pages.pageManager;

public class BaseTest {

    protected Page page;
    protected pageManager pages;

    @BeforeSuite(alwaysRun = true)
    public void loadConfig() {
        ConfigReader.loadConfig();
    }
    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        String browserName = null;
        String browser = (browserName != null) ? browserName : ConfigReader.getProperty("browser");
        boolean headless = Boolean.parseBoolean(ConfigReader.getProperty("headless"));
        String baseUrl = ConfigReader.getProperty("base.url");

        DriverFactory.initDriver(browser, headless);
        page = DriverFactory.getPage();
        page.navigate(baseUrl);

        pages = new pageManager(page);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.cleanup();
    }

}
