package com.example.order_manager_system.playwright;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;

public class CRUDTest {

    Playwright playwright;
    Browser browser;
    Page page;
    private static String baseUrl = "http://localhost:8080";
    private static String baseName = "Customer Test";
    private static String baseEmail= "customertest@gmail.com";
    
    @BeforeMethod
    public void setup(){
        playwright = Playwright.create();

        browser = playwright.chromium() //đổi engine nếu đổi trình duyệt khác, vd: firefox(),...
                .launch(new BrowserType.LaunchOptions()
                            .setHeadless(false) //mở chorme engine của playwright
                            .setChannel("chrome")); //chrome ở máy local

        page = browser.newPage(); //mở tab mới
    }

    @AfterMethod //chạy sau @Test dù fail
    public void teardown(){
        browser.close();
        playwright.close();
    }

    public void testCreateOrder(){
        page.navigate(baseUrl + "/orders/add");//truy cập web

        //Nhập KH
        page.getByLabel("Khách hàng").fill(baseName);
        page.getByLabel("Email").fill(baseEmail);
        page.getByLabel("Sản phẩm").fill("MacBook");
        page.getByLabel("Số tiền").fill("25000000");
        page.getByLabel("Phương thức thanh toán").selectOption("Card"); //chọn theo value

        page.getByRole( //tìm ptu dựa vào role
            AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Thêm")//tên nút
        ).click();

        System.out.println("Đã tạo đơn hàng!");
        PlaywrightAssertions.assertThat(
            page.getByText(baseName, new Page.GetByTextOptions().setExact(true))
        ).isVisible();
    }

    public void testEditOrder(){
        page.navigate(baseUrl + "/orders");
        //nút cập nhật của order đó
        Locator row = page.getByRole(
            AriaRole.ROW,
            new Page.GetByRoleOptions().setName(baseName)
        );

        row.getByRole(
            AriaRole.LINK,
            new Locator.GetByRoleOptions().setName("Sửa")
        ).click();

        page.locator("#customerName").fill(baseName); //dùng CSS
        page.getByLabel("Email").fill(baseEmail);
        page.getByLabel("Sản phẩm").fill("MacBook");
        page.getByLabel("Số tiền").fill("35000000");
        page.getByLabel("Phương thức thanh toán").selectOption("Cash");

        page.getByRole( 
            AriaRole.BUTTON,
            new Page.GetByRoleOptions().setName("Cập nhật")
        ).click();

        System.out.println("Đã sửa đơn hàng!");
        PlaywrightAssertions.assertThat(
            page.getByText(baseName, new Page.GetByTextOptions().setExact(true))
        ).isVisible();
    }

    public void testOpenDetailOrder(){
        page.navigate(baseUrl + "/orders");//truy cập web

        Locator row = page.getByRole(
            AriaRole.ROW,
            new Page.GetByRoleOptions().setName(baseName)
        );

        row.getByRole(
            AriaRole.LINK,
            new Locator.GetByRoleOptions().setName("Xem")
        ).click();

        System.out.println("Đã mở chi tiết đơn hàng!");
        PlaywrightAssertions.assertThat(
            page.getByText(baseName, new Page.GetByTextOptions().setExact(true))
        ).isVisible();
    }

    public void testDeleteOrder(){
        page.navigate(baseUrl + "/orders");

        Locator row = page.getByRole(
            AriaRole.ROW,
            new Page.GetByRoleOptions().setName(baseName)
        );

        row.getByRole(
            AriaRole.BUTTON,
            new Locator.GetByRoleOptions().setName("Xóa")
        ).click();

        System.out.println("Đã xóa đơn hàng!");
        PlaywrightAssertions.assertThat(
            page.getByText(baseName, new Page.GetByTextOptions().setExact(true))
        ).isHidden();//không hiển thị
    }

    @Test
    public void crudTest(){
        testCreateOrder();
        testOpenDetailOrder();
        testEditOrder();
        testDeleteOrder();
    }

}
