package pomPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login_Page {
    WebDriver G_driver;

    //Constructor
    public Login_Page(WebDriver L_driver){
        this.G_driver = L_driver;
    }

    //Locators
    By btn_bookAcall = By.xpath("//a[@id=\"book-a-call-navigation\"]");
    By btn_loginNavigation = By.xpath("(//button[text()='Login'])[1]");
    By txt_email = By.xpath("//*[@id='email']");
    By txt_password = By.xpath("//input[@id='password']");
    By btn_Login = By.xpath("//button[@type='submit']");


    //Action Methods
    public void bookCallbtn(){
        G_driver.findElement(btn_bookAcall).click();
    }
    public void logNavBtn(){
        G_driver.findElement(btn_loginNavigation).click();
    }
    public void setEmail(String user){
        G_driver.findElement(txt_email).sendKeys(user);
    }
    public void setPass(String pass){
        G_driver.findElement(txt_password).sendKeys(pass);
    }
    public void loginBtn(){
        G_driver.findElement(btn_Login).click();
    }
}



