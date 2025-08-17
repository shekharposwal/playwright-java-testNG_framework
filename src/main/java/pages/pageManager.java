package pages;

import com.microsoft.playwright.Page;

public class pageManager {

    private final Page page;
    // All pages
    private LoginPage loginPage;

    public pageManager(Page page) {
        this.page = page;
    }

    public LoginPage loginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage(page);
        }
        return loginPage;
    }
}
