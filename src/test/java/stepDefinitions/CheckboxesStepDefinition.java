package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import pageObjects.AllPagesLinks;
import pageObjects.CheckboxesPage;

public class CheckboxesStepDefinition {

    WebDriver driver = new ChromeDriver();
    AllPagesLinks allPages = new AllPagesLinks(driver);
    CheckboxesPage checkboxesPage = new CheckboxesPage(driver);

    @Given("open Checkbox page")
    public void openCheckboxPage(){
        System.out.println("-----openCheckboxPage started-----");
        allPages.navigateToCheckboxesPage();
        System.out.println("-----openCheckboxPage completed-----");
    }

    @When("click checkbox{int}")
    public void clickCheckbox(int checkbox) {
        System.out.println("-----clickCheckbox started-----");
        checkboxesPage.selectCheckbox(checkbox);
        System.out.println("-----clickCheckbox completed-----");
    }

    @Then("checkbox{int} should be selected")
    public void checkboxSelected(int checkbox){
        System.out.println("-----clickCheckbox started-----");
        //Assert.assertEquals(checkbox, checkboxesPage.selectedCheckbox());
        System.out.println("-----clickCheckbox completed-----");

    }
}
