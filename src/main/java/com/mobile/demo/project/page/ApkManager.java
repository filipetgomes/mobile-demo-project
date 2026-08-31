package com.mobile.demo.project.page;

import io.appium.java_client.android.AndroidDriver;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Duration;


@Slf4j
@Component
public class ApkManager {

    @Value("${app.package}")
    private String appPackage;

    @Autowired
    private AndroidDriver androidDriver;

    By btn_get_started = By.id("com.vitalpos.posmobile:id/btn_lets_go");
    By input_account_id= By.id("com.vitalpos.posmobile:id/fld_account_id");
    By input_account_username= By.id("com.vitalpos.posmobile:id/fld_username");
    By input_account_password= By.id("com.vitalpos.posmobile:id/fld_password");
    By btn_login= By.id("com.vitalpos.posmobile:id/btn_log_in");
    By title_location= By.id("com.vitalpos.posmobile:id/select_item_title");


    public boolean isApkInstalled() {
        return androidDriver.isAppInstalled(appPackage);
    }

    public void removeApk() {
        androidDriver.removeApp(appPackage);
        log.info("Apk [{}] removed.", appPackage);
    }

    public void clickGetStarted(){
        androidDriver.findElement(btn_get_started).click();
    }

    public void insertCredentials(String accountNumber, String username, String password){
        WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(input_account_id));
        androidDriver.findElement(input_account_id).sendKeys(accountNumber);
        androidDriver.findElement(input_account_username).sendKeys(username);
        androidDriver.findElement(input_account_password).sendKeys(password);
    }

    public void clickLogin(){
        androidDriver.findElement(btn_login).click();
    }

    public String getLocationTitle(){
        WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(title_location));
        return androidDriver.findElement(title_location).getText();
    }
}