package pageObjects;

import org.openqa.selenium.*;

public class CheckboxesPage {

    WebDriver driver;

    public CheckboxesPage(WebDriver driver){
        this.driver = driver;
    }

    By checkbox1_loc = By.xpath( "(//input[@type='checkbox'])[1]");
    By checkbox2_loc = By.xpath("/(//input[@type='checkbox'])[2]");
    //By selected_checkbox_loc = By.xpath("");

    public void selectCheckbox(int checkbox){
        if(checkbox==1){
            driver.findElement(checkbox1_loc).click();
        }
        else driver.findElement(checkbox2_loc).click();
    }

}
