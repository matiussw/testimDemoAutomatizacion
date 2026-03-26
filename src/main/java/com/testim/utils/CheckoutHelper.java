package com.testim.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class CheckoutHelper {

    private CheckoutHelper() {}

    /**
     * Hace scroll al label del checkbox de términos y lo clickea con
     * Selenium Actions para que React actualice su estado interno.
     *
     * @param driver WebDriver activo
     */
    public static void checkTermsCheckbox(WebDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
            "var span = document.querySelector('[data-react-toolbox=\"label\"]');" +
            "if(span) span.scrollIntoView({behavior:'instant',block:'center'});"
        );
        pause(300);
        WebElement cbSpan = driver.findElement(By.cssSelector("[data-react-toolbox='label']"));
        new Actions(driver).moveToElement(cbSpan).click().perform();
    }

    /**
     * Espera hasta {@code timeoutSeconds} a que el botón "Pay now" se habilite
     * y luego hace click vía JS.
     *
     * @param js             JavascriptExecutor del driver activo
     * @param timeoutSeconds Tiempo máximo de espera en segundos
     */
    public static void clickPayNowWhenEnabled(JavascriptExecutor js, int timeoutSeconds) {
        int iterations = timeoutSeconds * 5; // cada 200 ms
        for (int i = 0; i < iterations; i++) {
            pause(200);
            Object disabled = js.executeScript(
                "var btns = document.querySelectorAll('button');" +
                "for(var i=0;i<btns.length;i++){" +
                "  if(btns[i].textContent.trim()==='Pay now') return btns[i].disabled;" +
                "}" +
                "return true;"
            );
            if (Boolean.FALSE.equals(disabled)) break;
        }

        js.executeScript(
            "var btns = document.querySelectorAll('button');" +
            "for(var i=0;i<btns.length;i++){" +
            "  if(btns[i].textContent.trim()==='Pay now' && !btns[i].disabled){" +
            "    btns[i].scrollIntoView({behavior:'instant',block:'center'});" +
            "    btns[i].click(); break;" +
            "  }" +
            "}"
        );
    }

    private static void pause(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
