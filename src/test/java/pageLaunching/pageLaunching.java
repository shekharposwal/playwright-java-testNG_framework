package pageLaunching;

import base.BaseTest;
import pages.LoginPage;

public class pageLaunching extends BaseTest {

  protected LoginPage loginPage;


  private void  intializePages() {
    loginPage = new LoginPage(page);
  }

}
