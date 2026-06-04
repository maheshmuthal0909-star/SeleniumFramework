package com.selenium.utils;

import com.selenium.base.BaseTest;
import com.selenium.pages.AdminPage;
import com.selenium.pages.DashboardPage;

public class NavigationUtil
        extends BaseTest {

    public void navigateToAdmin() {

        DashboardPage dashboard =
                new DashboardPage(
                        getDriver());

        dashboard.clickAdmin();
    }

    public void navigateToAddUser() {

        DashboardPage dashboard =
                new DashboardPage(
                        getDriver());

        dashboard.clickAdmin();

        AdminPage adminPage =
                new AdminPage(
                        getDriver());

        adminPage.clickAddButton();
    }
}