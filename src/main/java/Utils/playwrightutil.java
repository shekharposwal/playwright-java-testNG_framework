package Utils;

import com.microsoft.playwright.*;

public class playwrightutil {


//    public static void launchBrowser(String browserName, Boolean isHeadless) {
//        playwright = Playwright.create();
//        switch (browserName.toLowerCase()) {
//            case "chrome":
//                browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(isHeadless));
//                break;
//            case "chromium":
//                browser = playwright.chromium().launch();
//                break;
//            case "firefox":
//                browser = playwright.firefox().launch();
//                break;
//            case "webkit":
//                browser = playwright.webkit().launch();
//                break;
//            default:
//                System.out.println("Unsupported browser: " + browserName);
//                return;
//        }
//        context = browser.newContext();
//        page = context.newPage();
//        System.out.println("Launching browser: " + browserName);
//    }
//
//    public static void openURL(String url) {
//        if (page == null) {
//            System.out.println("Browser is not launched. Please launch the browser first.");
//            return;
//        }
//        page.navigate(url);
//        System.out.println("Navigated to URL: " + url);
//    }
//
//    public static void closeBrowser() {
//        if (context != null) {
//            context.close();
//        }
//        if (browser != null) {
//            browser.close();
//        }
//        if (playwright != null) {
//            playwright.close();
//        }
//        System.out.println("Browser closed successfully.");
//    }
//
//    public static void fillInputField(String selector, String value) {
//        if (page == null) {
//            System.out.println("Browser is not launched. Please launch the browser first.");
//            return;
//        }
//        page.fill(selector, value);
//        System.out.println("Filled input field: " + selector + " with value: " + value);
//    }
//
//    public static void clickButton(String selector) {
//        if (page == null) {
//            System.out.println("Browser is not launched. Please launch the browser first.");
//            return;
//        }
//        page.click(selector);
//        System.out.println("Clicked button: " + selector);
//    }
//
//    public static void waitForSelector(String selector) {
//        if (page == null) {
//            System.out.println("Browser is not launched. Please launch the browser first.");
//            return;
//        }
//        page.waitForSelector(selector);
//        System.out.println("Waited for selector: " + selector);
//    }
//
//
//    public static  void selectOption(String selector, String value) {
//        if (page == null) {
//            System.out.println("Browser is not launched. Please launch the browser first.");
//            return;
//        }
//        page.selectOption(selector, value);
//        System.out.println("Selected option: " + value + " from selector: " + selector);
//    }
//
//    /**
//     * Example test method to demonstrate browser interaction.
//     * This method navigates to Google, fills the search box, and closes the browser.
//     */
//    public static void test() {
//        Playwright playwright = Playwright.create();
//        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
//        BrowserContext context = browser.newContext(); // like a fresh profile
//        Page page = context.newPage();
//        page.navigate("https://google.com");
//        page.fill("textarea[name='q']", "Playwright Java");
//        playwright.close();
//    }

    public static void openUrl(Page page, String url) {
        page.navigate(url);
    }

    public static void typeText(Page page, String selector, String text) {
        page.locator(selector).fill(text);
    }

    public static void click(Page page, String selector) {
        page.locator(selector).click();
    }

    public static String getText(Page page, String selector) {
        return page.locator(selector).innerText();
    }

}