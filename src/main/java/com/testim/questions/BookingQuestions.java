package com.testim.questions;

import com.testim.pages.BookingPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class BookingQuestions {

    private BookingQuestions() {}

    public static Question<Boolean> confirmationMessageIsDisplayed() {
        return actor -> {
            try {
               Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            try {
                return BookingPage.CONFIRMATION_MESSAGE
                        .resolveFor(actor)
                        .isDisplayed();
            } catch (Exception e) {
                return false;
            }
        };
    }

    public static Question<String> confirmationMessageText() {
        return Text.of(BookingPage.CONFIRMATION_MESSAGE);
    }
}
