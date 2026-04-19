package com.anhtester.Bai20_Multiple_Platform.testcases;

import com.anhtester.Bai20_Multiple_Platform.pages.LoginPage;
import com.anhtester.Bai20_Multiple_Platform.pages.MenuPage;
import com.anhtester.common.BaseTestTaurusApp;
import org.testng.annotations.Test;

public class MenuTest extends BaseTestTaurusApp {

    private LoginPage loginPage;
    private MenuPage menuPage;

    @Test
    public void testSearchTable() {
        loginPage = new LoginPage();
        // Khởi tạo trang Menu thông qua việc login nếu thành công
        menuPage = loginPage.login("admin", "admin");
        loginPage.verifyLoginSuccess();

        downloadDataFromServer(2);

        //menuPage = new MenuPage(); // Không cần khởi tạo trang Menu riêng

        menuPage.searchTable("Table 1");
        menuPage.checkTableResultTotal(1);
    }
}