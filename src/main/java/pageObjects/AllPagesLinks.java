package pageObjects;

import org.openqa.selenium.*;

public class AllPagesLinks {

    WebDriver driver;

    By loginPage_loc = By.xpath("//a[text()='Form Authentication']");
    By checkboxesPage_loc = By.xpath("//a[text()='Checkboxes']");
    By dropdownPage_loc = By.xpath("//a[text()='Dropdown']");


    public AllPagesLinks(WebDriver driver){
        this.driver=driver;
    }

    public void navigateToLoginPage(){
        driver.findElement(loginPage_loc).click();
    }

    public void navigateToCheckboxesPage(){
        driver.findElement(checkboxesPage_loc).click();
    }

    public void navigateToDropdownPage(){
        driver.findElement(dropdownPage_loc).click();
    }

}
