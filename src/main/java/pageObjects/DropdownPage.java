package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage {

    WebDriver driver;
    By dropdownList_loc = By.xpath("//select[@id='dropdown']");

    WebElement dropdown = driver.findElement(dropdownList_loc);
    Select select = new Select(dropdown);

    public DropdownPage(WebDriver driver){
        this.driver=driver;
    }

    public void selectOption1(){
        select.selectByVisibleText("Option 1");
    }

    public void selectOption2(){
        select.selectByVisibleText("Option 2");
    }
}
