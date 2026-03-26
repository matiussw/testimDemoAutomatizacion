package com.testim.tasks;

import com.testim.pages.BookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ClickSelectDestination implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(BookingPage.SELECT_DESTINATION_BTN));
    }

    public static ClickSelectDestination button() {
        return instrumented(ClickSelectDestination.class);
    }
}
