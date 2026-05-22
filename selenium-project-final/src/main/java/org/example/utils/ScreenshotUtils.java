package org.example.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtils {

    public static void tirarScreenshot(
            WebDriver driver,
            String nomeArquivo
    ) throws IOException {

        File origem =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

        File destino =
                new File("screenshots/" + nomeArquivo + ".png");

        FileUtils.copyFile(origem, destino);
    }
}