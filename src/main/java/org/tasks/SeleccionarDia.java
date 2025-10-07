package org.tasks;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Switch;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.userinterfaces.DatePinckerPage.*;



public class SeleccionarDia implements Task {

    private final String dia;
    private final boolean mesSiguiente;

    public SeleccionarDia(String dia, boolean mesSiguiente) {
        this.dia = dia;
        this.mesSiguiente = mesSiguiente;
    }

    public static SeleccionarDia delCalendario(String dia, boolean mesSiguiente) {
        return new SeleccionarDia(dia, mesSiguiente);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {


        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        WebElement frameElement = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(driver1 -> FRAME_DEMO.resolveFor(actor));

        driver.switchTo().frame(frameElement);

        actor.attemptsTo(Click.on(CAMPO_FECHA));


        if (mesSiguiente) {
            actor.attemptsTo(Click.on(BOTON_SIGUIENTE_MES));
        }


        actor.attemptsTo(Click.on(CALENDARIO.of(dia)));
    }
}
