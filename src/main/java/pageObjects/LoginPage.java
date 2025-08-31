package pageObjects;

import org.openqa.selenium.*;

public class LoginPage {

    private WebDriver driver;

    private By txt_username_loc = By.xpath("//input[@id='username']");
    private By txt_password_loc = By.xpath("//input[@id='password']");
    private By btn_login_loc = By.xpath("//i[text()=' Login']");
    private By txt_successMessage_loc = By.xpath("//h4[contains(text(),'Welcome to the Secure Area.')]");

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void enterUsername(String user){
        driver.findElement(txt_username_loc).sendKeys(user);
    }

    public void enterPassword(String pwd){
        driver.findElement(txt_password_loc).sendKeys(pwd);
    }

    public void clickLogin(){
        driver.findElement(btn_login_loc).click();
    }

    public String getSuccessLoginMessage(){
        WebElement successMessage = driver.findElement(txt_successMessage_loc);
        return successMessage.toString();
    }
}
