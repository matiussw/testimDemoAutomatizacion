package com.testim.tasks;

import com.testim.pages.BookingPage;
import com.testim.utils.CalendarHelper;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class FillSearchForm implements Task {

    private final String departure;
    private final String returnDate;
    private final String adults;
    private final String children;

    public FillSearchForm(String departure, String returnDate, String adults, String children) {
        this.departure  = departure;
        this.returnDate = returnDate;
        this.adults     = adults;
        this.children   = children;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            WaitUntil.the(BookingPage.DEPARTURE_DATE, WebElementStateMatchers.isVisible())
                     .forNoMoreThan(15).seconds()
        );

        CalendarHelper.selectDate(actor, BookingPage.DEPARTURE_DATE, departure);
        CalendarHelper.selectDate(actor, BookingPage.RETURN_DATE, returnDate);

        if (!adults.equals("0")) {
            actor.attemptsTo(Click.on(BookingPage.ADULTS_DROPDOWN));
            pause(400);
            actor.attemptsTo(
                WaitUntil.the(BookingPage.adultsOption(adults), WebElementStateMatchers.isVisible())
                         .forNoMoreThan(5).seconds(),
                Click.on(BookingPage.adultsOption(adults))
            );
        }

        if (!children.equals("0")) {
            actor.attemptsTo(Click.on(BookingPage.CHILDREN_DROPDOWN));
            pause(400);
            actor.attemptsTo(
                WaitUntil.the(BookingPage.childrenOption(children), WebElementStateMatchers.isVisible())
                         .forNoMoreThan(5).seconds(),
                Click.on(BookingPage.childrenOption(children))
            );
        }
    }

    private void pause(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static FillSearchForm with(String dep, String ret, String adults, String children) {
        return instrumented(FillSearchForm.class, dep, ret, adults, children);
    }
}
