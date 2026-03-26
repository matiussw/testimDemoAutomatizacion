package com.testim.tasks;

import com.testim.pages.BookingPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SelectDestination implements Task {

    private final String destination;

    public SelectDestination(String destination) {
        this.destination = destination;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            WaitUntil.the(BookingPage.destinationCard(destination), WebElementStateMatchers.isVisible())
                     .forNoMoreThan(10).seconds(),
            Click.on(BookingPage.destinationCard(destination))
        );
    }

    public static SelectDestination named(String name) {
        return instrumented(SelectDestination.class, name);
    }
}
