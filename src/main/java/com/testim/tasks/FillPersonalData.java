package com.testim.tasks;

import com.testim.pages.BookingPage;
import com.testim.utils.TempFileHelper;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Upload;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class FillPersonalData implements Task {

    private final String name;
    private final String email;
    private final String ssn;
    private final String phone;

    public FillPersonalData(String name, String email, String ssn, String phone) {
        this.name  = name;
        this.email = email;
        this.ssn   = ssn;
        this.phone = phone;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            WaitUntil.the(BookingPage.NAME_INPUT, WebElementStateMatchers.isVisible())
                     .forNoMoreThan(10).seconds()
        );

        actor.attemptsTo(
            Enter.theValue(name).into(BookingPage.NAME_INPUT),
            Enter.theValue(email).into(BookingPage.EMAIL_INPUT),
            Enter.theValue(ssn).into(BookingPage.SSN_INPUT),
            Enter.theValue(phone).into(BookingPage.PHONE_INPUT),
            Upload.theFile(TempFileHelper.createBookingDocument(name).toPath())
                  .to(BookingPage.FILE_UPLOAD)
        );
    }

    public static FillPersonalData with(String name, String email, String ssn, String phone) {
        return instrumented(FillPersonalData.class, name, email, ssn, phone);
    }
}
