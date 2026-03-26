package com.testim.utils;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

/**
 * Utilidades para interactuar con sliders de React Toolbox.
 * El slider NO es un input[type='range'] estándar sino un div custom,
 * por lo que se posiciona con un click calculado proporcionalmente.
 */
public class SliderHelper {

    private SliderHelper() {}

    /**
     * Hace click en el slider en la posición proporcional al valor indicado.
     *
     * @param actor  Actor de Screenplay (para resolver el Target)
     * @param slider Target del elemento slider
     * @param value  Valor deseado
     * @param min    Valor mínimo del slider
     * @param max    Valor máximo del slider
     */
    public static void setSliderValue(Actor actor, Target slider, int value, int min, int max) {
        WebDriver driver = net.serenitybdd.core.Serenity.getDriver();
        WebElement sliderEl = slider.resolveFor(actor).getElement();

        int width = sliderEl.getSize().getWidth();
        double fraction = (double) (value - min) / (max - min);
        int offsetX = (int) (fraction * width) - width / 2;

        new Actions(driver)
            .moveToElement(sliderEl, offsetX, 0)
            .click()
            .perform();
    }
}
