package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pageObjects.AllPagesLinks;
import pageObjects.LoginPage;

public class LoginStepDefinition {

    WebDriver driver;
    AllPagesLinks allPages = new AllPagesLinks(driver);
    LoginPage loginPage = new LoginPage(driver);

    @Given("open Login page")
    public void navigateToLoginPage(){
        System.out.println("-----navigateToLoginPage started-----");
        allPages.navigateToLoginPage();
        System.out.println("-----navigateToLoginPage completed-----");
    }

    @When("user enters username")
    public void enterUsername(){
        System.out.println("-----navigateToLoginPage started-----");
        loginPage.enterUsername("");
        System.out.println("-----navigateToLoginPage completed-----");
    }

    @And("user enters password")
    public void enterPassword(){
        System.out.println("-----navigateToLoginPage started-----");
        loginPage.enterPassword("");
        System.out.println("-----navigateToLoginPage completed-----");
    }

    @And("user clicks login")
    public void clickLogin(){
        System.out.println("-----navigateToLoginPage started-----");
        loginPage.clickLogin();
        System.out.println("-----navigateToLoginPage completed-----");
    }

    @Then("user should be logged in")
    public void validateUserLoggedIn(){
        System.out.println("-----navigateToLoginPage started-----");
        Assert.assertEquals(loginPage.getSuccessLoginMessage(), "");
        System.out.println("-----navigateToLoginPage completed-----");
    }



}
