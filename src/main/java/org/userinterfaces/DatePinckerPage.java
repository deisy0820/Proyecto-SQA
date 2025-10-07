package org.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DatePinckerPage {

    public static final Target FRAME_DEMO = Target.the("Frame demo datepicker")
            .located(By.cssSelector("iframe.demo-frame"));
    

    public static final Target CAMPO_FECHA = Target.the("campo para ingresar la" +
                    "fecha")
            .located(By.id("datepicker"));


    public static final Target CALENDARIO = Target.the("campo para ingresar l afecha")
            .locatedBy("//a[text()='{0}']");

    public static final Target BOTON_SIGUIENTE_MES = Target.the("Botón siguiente mes")
            .located(By.cssSelector(".ui-datepicker-next"));
}
