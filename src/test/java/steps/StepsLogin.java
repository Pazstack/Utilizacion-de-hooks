package com.eztest.login.steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;

public class StepsLogin {

    WebDriver driver;

    @Given("el usuario está en la página de login")
    public void elUsuarioEstaEnLaPaginaDeLogin() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @When("el usuario ingresa credenciales válidas")
    public void elUsuarioIngresaCredencialesValidas() {
        WebElement username = driver.findElement(By.id("user-name"));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));

        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        loginButton.click();
    }

    @Then("el usuario accede al sistema")
    public void elUsuarioAccedeAlSistema() {
        boolean isLoggedIn = driver.getCurrentUrl().contains("inventory");
        if (isLoggedIn) {
            System.out.println("Login exitoso.");
        } else {
            System.out.println("Login fallido.");
        }
        driver.quit();
    }
}