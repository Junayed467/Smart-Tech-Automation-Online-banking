
package com.cucumber.stepdef;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

import com.manage.BaseConfig;
import com.manage.DriverManager;
import com.selenium.pageobjectmodel.SeleniumPageObjectModel;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {

    WebDriver driver;

    @Given("Open the Browser")
    public void open_the_browser() {

        driver = DriverManager.getBrowser("Chrome");
        driver.manage().window().maximize();

    }

    @Given("Go to application")
    public void go_to_application() {

        driver.get(BaseConfig.getConfig("URL"));

    }

    @When("User able to go to login page")
    public void user_able_to_go_to_login_page() {

    }

    @When("put user {string}")
    public void put_user(String user) {

        System.out.println("User value from feature = " + user);

        new SeleniumPageObjectModel(driver)
            .getUser()
            .sendKeys(BaseConfig.getConfig(user));

    }

    @When("put Password {string}")
    public void put_password(String password) {

        System.out.println("Pass value from feature = " + password);

        new SeleniumPageObjectModel(driver)
            .getPassword()
            .sendKeys(BaseConfig.getConfig(password));

    }

    @When("click login btn")
    public void click_login_btn() {

        new SeleniumPageObjectModel(driver)
            .getLogin()
            .click();

    }

    @Then("user able to validate login success or failed based on {string} and {string}")
    public void user_able_to_validate_login_success_or_fail(
            String user, String pass) {

        SoftAssert sa = new SoftAssert();

        if (user.equals("USER_NAME") && pass.equals("PASSWORD")) {

            boolean logOutBtnIsDisplayed =
                    new SeleniumPageObjectModel(driver)
                    .getLogOut()
                    .isDisplayed();

            sa.assertEquals(logOutBtnIsDisplayed, true);

        } else {

            Alert obj = driver.switchTo().alert();

            String alertText = obj.getText();

            obj.accept();

            sa.assertEquals(
                    alertText,
                    "Invalid username or password"
            );

        }

        sa.assertAll();

    }

    @Then("close all browser")
    public void close_all_browser() {

        driver.quit();

    }

}
