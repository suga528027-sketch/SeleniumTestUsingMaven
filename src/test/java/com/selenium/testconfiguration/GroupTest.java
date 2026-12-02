
package com.selenium.testconfiguration;

import org.testng.annotations.Test;

public class GroupTest {

    @Test(groups = {"login"})
    public void loginTest() {
        System.out.println("Login Test Executed");
    }

    @Test(groups = {"login"})
    public void logoutTest() {
        System.out.println("Logout Test Executed");
    }

    @Test(groups = {"product"})
    public void searchProduct() {
        System.out.println("Search Product Executed");
    }

    @Test(groups = {"product"})
    public void verifyPrice() {
        System.out.println("Verify Price Executed");
    }

    @Test(groups = {"cart"})
    public void addToCart() {
        System.out.println("Add To Cart Executed");
    }
}
