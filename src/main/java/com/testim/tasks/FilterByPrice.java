package com.testim.tasks;

import com.testim.pages.BookingPage;
import com.testim.utils.SliderHelper;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class FilterByPrice implements Task {

    private static final int SLIDER_MIN = 100;
    private static final int SLIDER_MAX = 1800;

    private final int maxPrice;

    public FilterByPrice(String maxPrice) {
        this.maxPrice = Integer.parseInt(maxPrice);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Scroll.to(BookingPage.PRICE_SLIDER_CONTAINER),
            WaitUntil.the(BookingPage.PRICE_SLIDER, WebElementStateMatchers.isVisible())
                     .forNoMoreThan(5).seconds()
        );

        SliderHelper.setSliderValue(actor, BookingPage.PRICE_SLIDER, maxPrice, SLIDER_MIN, SLIDER_MAX);

        try { Thread.sleep(400); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public static FilterByPrice upTo(String maxPrice) {
        return instrumented(FilterByPrice.class, maxPrice);
    }
}
