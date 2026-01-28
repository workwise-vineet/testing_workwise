package testScriptFiles;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pomPages.Login_Page;
import java.time.Duration;

public class Login_Script {

    //G_driver stands for Global Driver
WebDriver G_driver;
    Login_Page lgnScript ;

//Methods to perform setup action
    @BeforeTest
public void setUp(){
        ChromeOptions chromeOpt = new ChromeOptions();  //For Chrome browser options
        chromeOpt.addArguments("--disable-notifications");
    G_driver = new ChromeDriver(chromeOpt);
    lgnScript = new Login_Page(G_driver);
    G_driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    G_driver.get("http://15.206.254.103:3000/");
}

@Test(priority = 1)
public void Login() throws InterruptedException {
    lgnScript.bookCallbtn();
    lgnScript.logNavBtn();
    lgnScript.setEmail("vineet+staging@letsworkwise.com");
    lgnScript.setPass("Abcdef@1234");
    lgnScript.loginBtn();
  //  Thread.sleep(5000);

    //Assertion by Title
    String actualTitle = G_driver.getTitle();
    Assert.assertTrue(actualTitle.toLowerCase().contains("vendor") || actualTitle.toLowerCase().contains("wise"),
            "Unexpected page Title : "+ actualTitle);
}

@AfterTest
    public void tearDown(){
        G_driver.quit();
        System.out.println("Login Page Test is Passed Successfully");
}


}
