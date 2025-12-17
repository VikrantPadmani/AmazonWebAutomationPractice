package testcases;

import baseStructure.baseTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pagesObject.loginPage;

import java.io.IOException;

public class loginPageTest extends baseTest {

    @Test
    public void setup() throws IOException {
      loginPage lp = new loginPage();
      lp.initializeDriver();
    }
}
