package com.testim.utils;

import org.openqa.selenium.JavascriptExecutor;

public class GalleryHelper {

    private GalleryHelper() {}

    /**
     * Hace click en "Load more" repetidamente hasta que no haya más páginas
     * o se alcance el límite de iteraciones.
     *
     * @param js        JavascriptExecutor del driver activo
     * @param maxClicks Número máximo de veces que se intentará paginar
     */
    public static void clickLoadMoreAll(JavascriptExecutor js, int maxClicks) {
        for (int i = 0; i < maxClicks; i++) {
            Object result = js.executeScript(
                "var btns = document.querySelectorAll('button');" +
                "for(var i=0;i<btns.length;i++){" +
                "  if(btns[i].textContent.trim()==='Load more' && !btns[i].disabled){" +
                "    btns[i].scrollIntoView({behavior:'instant',block:'center'});" +
                "    btns[i].click();" +
                "    return 'clicked';" +
                "  }" +
                "}" +
                "return 'no_more';"
            );
            if (!"clicked".equals(result)) break;
            pause(600);
        }
    }

    private static void pause(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
