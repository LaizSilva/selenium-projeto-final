package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    private WebDriver driver;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    By titulo = By.className("title");

    By addBackpack =
            By.id("add-to-cart-sauce-labs-backpack");

    By cart = By.className("shopping_cart_link");

    public String obterTituloPagina() {
        return driver.findElement(titulo).getText();
    }

    public void adicionarProduto() {
        driver.findElement(addBackpack).click();
    }

    public void abrirCarrinho() {
        driver.findElement(cart).click();
    }
}