package com.testim.tasks;

import com.testim.pages.BookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class NavigateToHome implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url("https://demo.testim.io/"));
         actor.attemptsTo(
            WaitUntil.the(BookingPage.SELECT_DESTINATION_BTN, WebElementStateMatchers.isVisible())
                     .forNoMoreThan(20).seconds()
        );
    }

    public static NavigateToHome page() {
        return instrumented(NavigateToHome.class);
    }
}
