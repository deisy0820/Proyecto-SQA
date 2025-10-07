package org.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static org.userinterfaces.DatePinckerPage.CAMPO_FECHA;


public class ValidarFechaSeleccionada implements Question<String> {
    @Override
    public String answeredBy(Actor actor) {

        return CAMPO_FECHA.resolveFor(actor).getAttribute("value");

    }

    public static ValidarFechaSeleccionada valor() {
        return new ValidarFechaSeleccionada();
    }
}
