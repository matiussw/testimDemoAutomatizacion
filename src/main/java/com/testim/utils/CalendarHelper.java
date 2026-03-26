package com.testim.utils;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.JavascriptExecutor;

/**
 * Utilidades para interactuar con el date picker de React Toolbox.
 * Los inputs son readonly — se navega el calendario con JS.
 */
public class CalendarHelper {

    private CalendarHelper() {}

    /**
     * Abre el date picker, navega al mes/año correcto y hace click en el día.
     *
     * @param actor     Actor de Screenplay
     * @param datePicker Target del input del date picker
     * @param dateStr   Fecha en formato MM/DD/YYYY
     */
    public static void selectDate(Actor actor, Target datePicker, String dateStr) {
        actor.attemptsTo(Click.on(datePicker));
        pause(700);

        String[] parts = dateStr.split("/");
        int targetMonth = Integer.parseInt(parts[0]) - 1;
        int targetDay   = Integer.parseInt(parts[1]);
        int targetYear  = Integer.parseInt(parts[2]);

        JavascriptExecutor js = (JavascriptExecutor) net.serenitybdd.core.Serenity.getDriver();

        js.executeScript(
            "var months=['January','February','March','April','May','June'," +
            "            'July','August','September','October','November','December'];" +
            "var tM=arguments[0], tD=arguments[1], tY=arguments[2];" +
            "function getCalHeader(){" +
            "  var sels=[" +
            "    '[data-react-toolbox=\"calendar\"] span'," +
            "    '[data-react-toolbox=\"calendar\"] h3'," +
            "    '[data-react-toolbox=\"dialog\"] span'," +
            "    '[data-react-toolbox=\"dialog\"] h3'" +
            "  ];" +
            "  for(var s=0;s<sels.length;s++){" +
            "    var els=document.querySelectorAll(sels[s]);" +
            "    for(var i=0;i<els.length;i++){" +
            "      var t=els[i].textContent.trim();" +
            "      if(/^[A-Z][a-z]+ \\d{4}$/.test(t)) return els[i];" +
            "    }" +
            "  }" +
            "  return null;" +
            "}" +
            "for(var attempt=0;attempt<30;attempt++){" +
            "  var h=getCalHeader(); if(!h) break;" +
            "  var parts=h.textContent.trim().split(' ');" +
            "  var cM=months.indexOf(parts[0]),cY=parseInt(parts[1]);" +
            "  var diff=(tY*12+tM)-(cY*12+cM);" +
            "  if(diff===0) break;" +
            "  var calEl=h.closest('[data-react-toolbox=\"calendar\"]')||h.closest('[data-react-toolbox=\"dialog\"]');" +
            "  if(!calEl) break;" +
            "  var navBtns=calEl.querySelectorAll('button');" +
            "  if(navBtns.length===0) break;" +
            "  if(diff<0) navBtns[0].click();" +
            "  else navBtns[navBtns.length-1].click();" +
            "}" +
            "var days=document.querySelectorAll('[data-react-toolbox=\"day\"] span');" +
            "for(var di=0;di<days.length;di++){" +
            "  if(days[di].textContent.trim()===String(tD)){days[di].click();break;}" +
            "}" +
            "var dialogBtns=document.querySelectorAll('[data-react-toolbox=\"dialog\"] button');" +
            "for(var bi=0;bi<dialogBtns.length;bi++){" +
            "  var txt=dialogBtns[bi].textContent.trim();" +
            "  if(txt==='Ok'||txt==='OK'){dialogBtns[bi].click();break;}" +
            "}",
            targetMonth, targetDay, targetYear
        );

        pause(500);
    }

    private static void pause(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
