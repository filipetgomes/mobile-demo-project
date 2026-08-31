package com.mobile.demo.project.cucumber.hooks;

import com.mobile.demo.project.config.AppiumDriverConfig;
import com.mobile.demo.project.page.ApkManager;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.springframework.beans.factory.annotation.Autowired;

public class AppiumHooks {

    @Autowired
    private ApkManager apkManager;

    @Autowired
    private AppiumDriverConfig driverConfig;

    @Autowired
    private AndroidDriver androidDriver;

    @Before
    public void setUp() {
        // Driver is now managed by Spring container as a bean
    }

    @After
    public void tearDown() {
        if (apkManager.isApkInstalled()) {
            apkManager.removeApk();
        }
        driverConfig.quitDriver(androidDriver);
    }
}
