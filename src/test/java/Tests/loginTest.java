package Tests;

import Utils.playwrightutil;
import base.BaseTest;
import org.testng.annotations.Test;

public class loginTest extends BaseTest {


    @Test
    public void loginTest() {
        pages.loginPage().login("username", "password");
    }

}
