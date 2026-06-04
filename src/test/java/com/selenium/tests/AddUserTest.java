package com.selenium.tests;

import org.testng.annotations.Test;

import com.selenium.base.BaseTest;
import com.selenium.utils.NavigationUtil;

public class AddUserTest
        extends BaseTest {

    @Test
    public void verifyAddUserPage() {

        loginToOrangeHRM();

        NavigationUtil navigation =
                new NavigationUtil();

        navigation.navigateToAddUser();
    }
}