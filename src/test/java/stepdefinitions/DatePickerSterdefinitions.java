package stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.actors.Cast;
import net.serenitybdd.screenplay.actors.OnStage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.questions.CampoBloqueado;
import org.questions.ValidarFechaSeleccionada;
import org.tasks.AbrirPaginaWeb;
import org.tasks.SeleccionarDia;
import org.userinterfaces.AbrirPaginaWebPage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;
import static org.userinterfaces.DatePinckerPage.CAMPO_FECHA;
import static org.userinterfaces.DatePinckerPage.FRAME_DEMO;


public class DatePickerSterdefinitions {

    Actor usuario = Actor.named("Deisy");

    @Managed(driver = "chrome")
    WebDriver suNavegador;

    private AbrirPaginaWebPage abrirPagina;

    @Before
    public void configurar() {
        OnStage.setTheStage(new Cast());
        usuario = Actor.named("usuario");
        usuario.can(BrowseTheWeb.with(suNavegador));
        OnStage.setTheStage(new Cast());
        OnStage.theActorCalled("usuario");
    }


    @Given("que el usuario ingresa a la pagina web")
    public void que_el_usuario_ingresa_a_la_pagina_web() {
        usuario.attemptsTo(AbrirPaginaWeb.at(abrirPagina));
    }

    @When("el usuario selecciona el dia {int} del mes actual")
    public void el_usuario_selecciona_el_dia_del_mes_actual(Integer dia) {
        usuario.attemptsTo(SeleccionarDia.delCalendario(dia.toString(),false));

    }
    @When("el usuario selecciona el dia {int} del mes siguiente")
    public void el_usuario_selecciona_el_dia_del_mes_siguiente(Integer dia) {
        usuario.attemptsTo(SeleccionarDia.delCalendario(dia.toString(), true));

    }
    @Then("el debe validar que la fecha seleccionada esta en el campo texto")
    public void el_debe_validar_que_la_fecha_seleccionada_esta_en_el_campo_texto() {
        usuario.should(
                seeThat(ValidarFechaSeleccionada.valor(), is("10/15/2025"))
        );
    }

    @Then("el debe validar que la fecha seleccionada para este mes")
    public void elDebeValidarQueLaFechaSeleccionadaParaEsteMes() {
        usuario.should(
                seeThat(ValidarFechaSeleccionada.valor(), is("11/10/2025"))
        );
    }


    @Then("el debe validar que no permite ingresar en el campo")
    public void el_debe_validar_que_no_permite_ingresar_en_el_campo() {
        usuario.should(
                seeThat(CampoBloqueado.estado(), is(true))
        );
    }
}
