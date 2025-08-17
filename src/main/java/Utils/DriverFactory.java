package Utils;
import com.microsoft.playwright.*;

import java.util.Arrays;
import java.util.Objects;

public class DriverFactory {

    private static ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<>();
    private static ThreadLocal<Browser> tlBrowser = new ThreadLocal<>();
    private static ThreadLocal<BrowserContext> tlContext = new ThreadLocal<>();
    private static ThreadLocal<Page> tlPage = new ThreadLocal<>();

    /**
     * Initialize driver based on browser name.
     */
    public static void initDriver(String browserName, boolean isHeadless) {
        Playwright playwright = Playwright.create();
        Browser browser;

        switch (browserName.toLowerCase()) {
            case "chrome":
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                        .setChannel("chrome")
                        .setHeadless(isHeadless).setArgs(Arrays.asList(new String[]{"--start-maximized"})));
                break;

            case "chromium":
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                        .setHeadless(isHeadless));
                break;

            case "firefox":
                browser = playwright.firefox().launch(new BrowserType.LaunchOptions()
                        .setHeadless(isHeadless));
                break;

            case "webkit":
                browser = playwright.webkit().launch(new BrowserType.LaunchOptions()
                        .setHeadless(isHeadless));
                break;

            case "edge":
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                        .setChannel("msedge")
                        .setHeadless(isHeadless));
                break;

            default:
                throw new IllegalArgumentException("❌ Unsupported browser: " + browserName);
        }

        BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
        Page page = context.newPage();

        tlPlaywright.set(playwright);
        tlBrowser.set(browser);
        tlContext.set(context);
        tlPage.set(page);
    }

    public static Page getPage() {
        return tlPage.get();
    }

    public static BrowserContext getContext() {
        return tlContext.get();
    }

    public static Browser getBrowser() {
        return tlBrowser.get();
    }

    public static void cleanup() {
        if (Objects.nonNull(tlContext.get())) {
            tlContext.get().close();
        }
        if (Objects.nonNull(tlBrowser.get())) {
            tlBrowser.get().close();
        }
        if (Objects.nonNull(tlPlaywright.get())) {
            tlPlaywright.get().close();
        }
    }
}
