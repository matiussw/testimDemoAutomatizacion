package com.testim.tasks;

import com.testim.utils.CheckoutHelper;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AcceptTermsAndPay implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = net.serenitybdd.core.Serenity.getDriver();
        JavascriptExecutor js = (JavascriptExecutor) driver;

        CheckoutHelper.checkTermsCheckbox(driver);
        CheckoutHelper.clickPayNowWhenEnabled(js, 5);
    }

    public static AcceptTermsAndPay now() {
        return instrumented(AcceptTermsAndPay.class);
    }
}
