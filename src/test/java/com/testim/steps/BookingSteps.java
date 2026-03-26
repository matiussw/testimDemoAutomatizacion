package com.testim.steps;

import com.testim.pages.BookingPage;
import com.testim.questions.BookingQuestions;
import com.testim.tasks.BookingTasks;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.is;

public class BookingSteps {

    private Actor traveler;

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
        traveler = OnStage.theActorCalled("Traveler");
    }

    @Given("the user is on the Testim booking homepage")
    public void userIsOnHomepage() {
        traveler.attemptsTo(BookingTasks.navigateToHome());
    }

    @When("the user sets departure date {string}, return date {string}, {string} adults and {string} children")
    public void fillSearchForm(String dep, String ret, String adults, String children) {
        traveler.attemptsTo(BookingTasks.fillSearchForm(dep, ret, adults, children));
    }

    @And("the user clicks SELECT DESTINATION")
    public void clickSelectDestination() {
        traveler.attemptsTo(BookingTasks.clickSelectDestination());
    }

    @And("the user clicks LOAD MORE to display all destinations")
    public void loadMore() {
        traveler.attemptsTo(BookingTasks.loadAllDestinations());
    }

    @And("the user filters price up to {string}")
    public void filterPrice(String maxPrice) {
        traveler.attemptsTo(BookingTasks.filterByPrice(maxPrice));
    }

    @And("the user selects the destination {string}")
    public void selectDestination(String destination) {
        traveler.attemptsTo(BookingTasks.selectDestination(destination));
    }

    @And("the user fills in name {string}, email {string}, SSN {string}, phone {string} and uploads a file")
    public void fillPersonalData(String name, String email, String ssn, String phone) {
        traveler.attemptsTo(BookingTasks.fillPersonalData(name, email, ssn, phone));
    }

    @And("the user applies promo code {string}")
    public void applyPromoCode(String code) {
        traveler.attemptsTo(BookingTasks.applyPromoCode(code));
    }

    @And("the user checks I agree to the terms and conditions")
    public void checkTerms() {
        traveler.attemptsTo(
            WaitUntil.the(BookingPage.TERMS_CHECKBOX, WebElementStateMatchers.isVisible())
                     .forNoMoreThan(10).seconds()
        );
    }

    @And("the user clicks PAY NOW")
    public void clickPayNow() {
        traveler.attemptsTo(BookingTasks.acceptTermsAndPay());
    }

    @Then("the confirmation message {string} should be displayed")
    public void confirmationIsDisplayed(String expectedMessage) {
        traveler.should(
            seeThat(BookingQuestions.confirmationMessageIsDisplayed(), is(true))
        );
        String actual = BookingQuestions.confirmationMessageText().answeredBy(traveler);
        assertThat(actual).containsIgnoringCase(expectedMessage);
    }
}
