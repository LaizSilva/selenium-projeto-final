package org.example.tests;

import org.example.base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

public class CarrinhoTest extends BaseTest {

    @Test
    public void deveAdicionarProdutoAoCarrinho()
            throws InterruptedException {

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

        String produto =
                driver.findElement(By.className("inventory_item_name"))
                        .getText();

        Assertions.assertEquals(
                "Sauce Labs Backpack",
                produto
        );
    }
}