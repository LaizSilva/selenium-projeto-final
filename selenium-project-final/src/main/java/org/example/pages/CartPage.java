package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    By produto = By.className("inventory_item_name");

    public String obterNomeProduto() {
        return driver.findElement(produto).getText();
    }
}