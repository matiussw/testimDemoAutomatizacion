package com.testim.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BookingPage extends PageObject {

    public static final Target DEPARTURE_DATE =
            Target.the("departure date picker")
                    .located(By.xpath("(//div[@data-react-toolbox='date-picker'])[1]//input"));

    public static final Target RETURN_DATE =
            Target.the("return date picker")
                    .located(By.xpath("(//div[@data-react-toolbox='date-picker'])[2]//input"));

    public static final Target ADULTS_DROPDOWN =
            Target.the("adults dropdown")
                    .located(By.xpath(
                            "(//div[@data-react-toolbox='dropdown']" +
                                    "[contains(@class,'WhiteDropDown__dropdown')])[1]"
                    ));

    public static final Target CHILDREN_DROPDOWN =
            Target.the("children dropdown")
                    .located(By.xpath(
                            "(//div[@data-react-toolbox='dropdown']" +
                                    "[contains(@class,'WhiteDropDown__dropdown')])[2]"
                    ));

    public static Target adultsOption(String value) {
        return Target.the("adults option: " + value)
                .located(By.xpath(
                        "(//div[@data-react-toolbox='dropdown']" +
                                "[contains(@class,'WhiteDropDown__dropdown')])[1]" +
                                "//ul//li[normalize-space()='" + value + "']"
                ));
    }

    public static Target childrenOption(String value) {
        return Target.the("children option: " + value)
                .located(By.xpath(
                        "(//div[@data-react-toolbox='dropdown']" +
                                "[contains(@class,'WhiteDropDown__dropdown')])[2]" +
                                "//ul//li[normalize-space()='" + value + "']"
                ));
    }

    public static final Target SELECT_DESTINATION_BTN =
            Target.the("Select Destination button")
                    .located(By.xpath("//button[normalize-space()='Select Destination']"));

    public static final Target LOAD_MORE_BTN =
            Target.the("Load more button")
                    .located(By.xpath("//button[normalize-space()='Load more']"));

    public static final Target PRICE_SLIDER_CONTAINER =
            Target.the("price slider container")
                    .located(By.cssSelector(".Gallery__price-filter___30IUc"));

    public static final Target PRICE_SLIDER =
            Target.the("price slider")
                    .located(By.cssSelector("[data-react-toolbox='slider']"));

    public static Target destinationCard(String name) {
        return Target.the("Book button for: " + name)
                .located(By.xpath(
                        "//div[contains(@class,'GalleryItem__gallery-item')]" +
                                "[.//h5[normalize-space()='" + name + "']]" +
                                "//button[normalize-space()='Book']"
                ));
    }

    public static final Target NAME_INPUT =
            Target.the("name input")
                    .located(By.cssSelector("input[required][maxlength='30']"));

    public static final Target EMAIL_INPUT =
            Target.the("email input")
                    .located(By.cssSelector("input[type='email']"));

    public static final Target SSN_INPUT =
            Target.the("SSN input")
                    .located(By.xpath(
                            "(//div[contains(@class,'CustomerInfo__input')])[3]//input"));

    public static final Target PHONE_INPUT =
            Target.the("phone input")
                    .located(By.cssSelector("input[type='tel']"));

    public static final Target FILE_UPLOAD =
            Target.the("file upload input")
                    .located(By.cssSelector("input[type='file']"));

    public static final Target PROMO_CODE_INPUT =
            Target.the("promo code input")
                    .located(By.cssSelector("input[name='promo']"));

    public static final Target APPLY_PROMO_BTN =
            Target.the("Apply promo button")
                    .located(By.xpath("//button[normalize-space()='Apply']"));

    public static final Target TERMS_CHECKBOX =
            Target.the("terms checkbox label")
                    .located(By.cssSelector("[data-react-toolbox='checkbox']"));

    public static final Target PAY_NOW_BTN =
            Target.the("Pay now button")
                    .located(By.xpath("//button[normalize-space()='Pay now']"));

    public static final Target CONFIRMATION_MESSAGE =
            Target.the("Booked confirmation button")
                    .located(By.xpath("//button[normalize-space()='Booked']"));
}
