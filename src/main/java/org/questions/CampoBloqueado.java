package org.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actions.Switch;
import org.openqa.selenium.WebElement;

import static org.userinterfaces.DatePinckerPage.*;

public class CampoBloqueado implements Question<Boolean>{


    @Override
    public Boolean answeredBy(Actor actor) {

        WebElement iframe = FRAME_DEMO.resolveFor(actor);
        actor.attemptsTo(Switch.toFrame(iframe));

        WebElement campo = CAMPO_FECHA.resolveFor(actor);


        campo.clear();
        campo.sendKeys("A"); // intento manual
        String valorManual = campo.getAttribute("value");


        CAMPO_FECHA.resolveFor(actor).click();
        CALENDARIO.of("10").resolveFor(actor).click();
        String valorFinal = CAMPO_FECHA.resolveFor(actor).getAttribute("value");

        actor.attemptsTo(Switch.toFrame((WebElement) null));


        return !valorManual.equals(valorFinal);
    }

    public static CampoBloqueado estado() {
        return new CampoBloqueado();
    }
}
