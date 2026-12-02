package com.selenium.parallelexecution;

import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void validLogin() throws InterruptedException {
        System.out.println("Login Test - Thread: "
                + Thread.currentThread().getId());
        Thread.sleep(2000);
    }

    @Test
    public void invalidLogin() throws InterruptedException {
        System.out.println("Invalid Login - Thread: "
                + Thread.currentThread().getId());
        Thread.sleep(2000);
    }
}
