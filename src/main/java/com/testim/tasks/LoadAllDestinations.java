package com.testim.tasks;

import com.testim.utils.GalleryHelper;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import org.openqa.selenium.JavascriptExecutor;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class LoadAllDestinations implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        JavascriptExecutor js = (JavascriptExecutor) net.serenitybdd.core.Serenity.getDriver();
        GalleryHelper.clickLoadMoreAll(js, 10);
    }

    public static LoadAllDestinations now() {
        return instrumented(LoadAllDestinations.class);
    }
}
