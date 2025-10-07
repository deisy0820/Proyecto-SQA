Feature: el usuario deben ingresar a la pagina jqueryui a la opcion de calendario y seleccionar fechas en dicha pagina

  Background: Precondition
    Given que el usuario ingresa a la pagina web

  Scenario: yo como usuario deseo reservar una cita en el mes actual
    When el usuario selecciona el dia 15 del mes actual
    Then el debe validar que la fecha seleccionada esta en el campo texto


  Scenario: yo como usuario deseo reservar una cita del mes siguiente
    When el usuario selecciona el dia 10 del mes siguiente
    Then el debe validar que la fecha seleccionada para este mes


  Scenario: yo como usuario deseo validar que el campo fecha esta bloqueado
    Then el debe validar que no permite ingresar en el campo
