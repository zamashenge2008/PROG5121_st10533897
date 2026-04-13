/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Testpackage;

import com.mycompany.quickchat.login;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class LoginTest {
    public static void main(String[] args) {
        // Create a test user
        login testUser = new login(
                "John",
                "Doe",
                "john_doe",
                "Password1!",
                "+271234567890"
        );

        // Register user
        String registrationMessage = testUser.registerUser();
        System.out.println("Registration: " + registrationMessage);

        // Only proceed with login if registration succeeds
        if (registrationMessage.equals("User has been registered successfully.")) {
            System.out.println("\n=== Login Tests ===");

            // Test case 1: Correct credentials
            boolean result1 = testUser.logInUser("john_doe", "Password1!");
            System.out.println("Test 1 (correct credentials): " + testUser.returnLoginStatus(result1));

            // Test case 2: Incorrect username
            boolean result2 = testUser.logInUser("jane_doe", "Password1!");
            System.out.println("Test 2 (wrong username): " + testUser.returnLoginStatus(result2));

            // Test case 3: Incorrect password
            boolean result3 = testUser.logInUser("john_doe", "WrongPass123!");
            System.out.println("Test 3 (wrong password): " + testUser.returnLoginStatus(result3));

            // Test case 4: Both username and password incorrect
            boolean result4 = testUser.logInUser("jane_doe", "WrongPass123!");
            System.out.println("Test 4 (both wrong): " + testUser.returnLoginStatus(result4));
        }
    }
}
