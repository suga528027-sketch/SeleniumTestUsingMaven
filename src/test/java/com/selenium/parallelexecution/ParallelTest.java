
package com.selenium.parallelexecution;

import org.testng.annotations.Test;

public class ParallelTest {

    @Test
    public void testLogin() throws InterruptedException {
        System.out.println("Login Test - Thread: "
                + Thread.currentThread().getId());
        Thread.sleep(2000);
    }

    @Test
    public void testRegistration() throws InterruptedException {
        System.out.println("Registration Test - Thread: "
                + Thread.currentThread().getId());
        Thread.sleep(2000);
    }

    @Test
    public void testSearch() throws InterruptedException {
        System.out.println("Search Test - Thread: "
                + Thread.currentThread().getId());
        Thread.sleep(2000);
    }

    @Test
    public void testLogout() throws InterruptedException {
        System.out.println("Logout Test - Thread: "
                + Thread.currentThread().getId());
        Thread.sleep(2000);
    }
}
