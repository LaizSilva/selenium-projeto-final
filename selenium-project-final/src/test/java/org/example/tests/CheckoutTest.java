package org.example.tests;

import org.example.base.BaseTest;
import org.example.utils.ScreenshotUtils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.By;

import java.io.IOException;

public class CheckoutTest extends BaseTest {

    @Test
    public void deveFinalizarCompra()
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

        driver.findElement(
                        By.id("add-to-cart-sauce-labs-backpack"))
                .click();

        Thread.sleep(1000);

        driver.findElement(
                        By.className("shopping_cart_link"))
                .click();

        Thread.sleep(1000);

        driver.findElement(By.id("checkout"))
                .click();

        Thread.sleep(1000);

        driver.findElement(By.id("first-name"))
                .sendKeys("Laiz");

        Thread.sleep(1000);

        driver.findElement(By.id("last-name"))
                .sendKeys("Teste");

        Thread.sleep(1000);

        driver.findElement(By.id("postal-code"))
                .sendKeys("00000");

        Thread.sleep(1000);

        driver.findElement(By.id("continue"))
                .click();

        Thread.sleep(1000);

        driver.findElement(By.id("finish"))
                .click();

        Thread.sleep(1000);

        ScreenshotUtils.tirarScreenshot(
                driver,
                "checkout_sucesso"
        );

        String mensagem =
                driver.findElement(By.className("complete-header"))
                        .getText();

        Assertions.assertEquals(
                "Thank you for your order!",
                mensagem
        );
    }

    @Test
    public void naoDeveFinalizarCheckoutSemDados()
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

        driver.findElement(
                        By.id("add-to-cart-sauce-labs-backpack"))
                .click();

        Thread.sleep(1000);

        driver.findElement(
                        By.className("shopping_cart_link"))
                .click();

        Thread.sleep(1000);

        driver.findElement(By.id("checkout"))
                .click();

        Thread.sleep(1000);

        driver.findElement(By.id("continue"))
                .click();

        Thread.sleep(1000);

        ScreenshotUtils.tirarScreenshot(
                driver,
                "checkout_invalido"
        );

        String erro =
                driver.findElement(By.cssSelector("h3"))
                        .getText();

        Assertions.assertTrue(
                erro.contains("First Name")
        );
    }
}