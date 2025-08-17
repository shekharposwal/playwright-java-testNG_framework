package pages;

import com.microsoft.playwright.Page;
import Utils.playwrightutil;

public class LoginPage {
    private final Page page;

    // Locators
    private final String usernameInput = "//*[@data-test='username']";
    private final String passwordInput = "//*[@data-test='password']";
    private final String loginButton   = "//*[@data-test='login-button']";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void login(String username, String password) {
        playwrightutil.typeText(page, usernameInput, username);
        playwrightutil.typeText(page, passwordInput, password);
        playwrightutil.click(page, loginButton);
    }
}
