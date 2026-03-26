package com.testim.tasks;

import com.testim.pages.BookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ApplyPromoCode implements Task {

    private final String code;

    public ApplyPromoCode(String code) {
        this.code = code;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Enter.theValue(code).into(BookingPage.PROMO_CODE_INPUT)
        );
       actor.attemptsTo(
            WaitUntil.the(BookingPage.APPLY_PROMO_BTN, WebElementStateMatchers.isCurrentlyEnabled())
                     .forNoMoreThan(5).seconds(),
            Click.on(BookingPage.APPLY_PROMO_BTN)
        );
    }

    public static ApplyPromoCode code(String promoCode) {
        return instrumented(ApplyPromoCode.class, promoCode);
    }
}
