package com.mobile.demo.project.cucumber.steps;

import com.mobile.demo.project.page.ApkManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.springframework.beans.factory.annotation.Autowired;

public class MainSteps {

    @Autowired
    private ApkManager apkManager;

    @Given("The user installs the application")
    public void given_TheUserInstallTheApplication() {
        Assert.assertTrue(apkManager.isApkInstalled());
    }
    @When("Click GET STARTED button")
    public void clicking_get_started_button() {
        apkManager.clickGetStarted();
    }
    @And("Insert the credentials {string}, {string}, {string}")
    public void insert_the_credentials(String accountNumber, String username, String password) throws InterruptedException {
        apkManager.insertCredentials(accountNumber, username, password);
    }
    @And("Click Login")
    public void click_login() {
        apkManager.clickLogin();
    }
    @Then("The user is taken to the Location selection screen")
    public void the_user_is_taken_to_the_location_selection_screen() {
        String actualLocationTitle = apkManager.getLocationTitle();
        String expectedLocationTitle = "SELECT A LOCATION";
        Assert.assertEquals(expectedLocationTitle, actualLocationTitle);
    }

}