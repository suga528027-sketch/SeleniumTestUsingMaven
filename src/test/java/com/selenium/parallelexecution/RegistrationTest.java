
package com.selenium.parallelexecution;

import org.testng.annotations.Test;

public class RegistrationTest {

    @Test
    public void newUserRegistration() throws InterruptedException {
        System.out.println("Registration Test - Thread: "
                + Thread.currentThread().getId());
        Thread.sleep(2000);
    }

    @Test
    public void existingUserRegistration() throws InterruptedException {
        System.out.println("Existing User - Thread: "
                + Thread.currentThread().getId());
        Thread.sleep(2000);
    }
}
