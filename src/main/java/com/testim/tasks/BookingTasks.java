package com.testim.tasks;

public class BookingTasks {

    private BookingTasks() {}

    public static NavigateToHome navigateToHome() {
        return NavigateToHome.page();
    }

    public static FillSearchForm fillSearchForm(String dep, String ret, String adults, String children) {
        return FillSearchForm.with(dep, ret, adults, children);
    }

    public static ClickSelectDestination clickSelectDestination() {
        return ClickSelectDestination.button();
    }

    public static LoadAllDestinations loadAllDestinations() {
        return LoadAllDestinations.now();
    }

    public static FilterByPrice filterByPrice(String max) {
        return FilterByPrice.upTo(max);
    }

    public static SelectDestination selectDestination(String name) {
        return SelectDestination.named(name);
    }

    public static FillPersonalData fillPersonalData(String name, String email, String ssn, String phone) {
        return FillPersonalData.with(name, email, ssn, phone);
    }

    public static ApplyPromoCode applyPromoCode(String code) {
        return ApplyPromoCode.code(code);
    }

    public static AcceptTermsAndPay acceptTermsAndPay() {
        return AcceptTermsAndPay.now();
    }
}
