package org.example.tests;

import org.example.base.BaseTest;
import org.example.utils.ScreenshotUtils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;

import java.io.IOException;

public class LoginTest extends BaseTest {

    @Test
    public void deveRealizarLoginComSucesso()
            throws InterruptedException, IOException {

        Thread.sleep(1000);

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        Thread.sleep(1000);

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        Thread.sleep(1000);

        driver.findElement(By.id("login-button"))
                .click();

        Thread.sleep(1000);

        ScreenshotUtils.tirarScreenshot(
                driver,
                "login_sucesso"
        );

        String titulo =
                driver.findElement(By.className("title"))
                        .getText();

        Assertions.assertEquals(
                "Products",
                titulo
        );
    }

    @Test
    public void naoDeveRealizarLoginInvalido()
            throws InterruptedException, IOException {

        Thread.sleep(1000);

        driver.findElement(By.id("user-name"))
                .sendKeys("usuario_errado");

        Thread.sleep(1000);

        driver.findElement(By.id("password"))
                .sendKeys("senha_errada");

        Thread.sleep(1000);

        driver.findElement(By.id("login-button"))
                .click();

        Thread.sleep(1000);

        ScreenshotUtils.tirarScreenshot(
                driver,
                "login_invalido"
        );

        String erro =
                driver.findElement(By.cssSelector("h3"))
                        .getText();

        Assertions.assertTrue(
                erro.contains("Username and password")
        );
    }
}