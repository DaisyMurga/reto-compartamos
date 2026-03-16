@android @booking
Feature: Reservar alojamiento en Booking desde un dispositivo Android
  Como usuario de la aplicación Booking en un dispositivo Android
  Quiero poder ver la página principal de Booking y sus elementos clave
  Para poder buscar y reservar alojamiento de manera eficiente

  Background:
    Given que la aplicación Booking está abierta en el dispositivo Android
    And cierro la ventana de notificaciones si está presente
    And la página principal de Booking debe estar visible

  @smoke
  Scenario Outline: Buscar el destino cusco
    When escribo "<Destino>" en el campo de búsqueda de destino
    And selecciono la opción "<opcion>" de las sugerencias de búsqueda
    And selecciono fechas de viaje "<fecha_inicio>" a "<fecha_fin>"
    And selecciono "<habitaciones>" habitaciones
    And selecciono "<adultos>" adultos
    And selecciono "<ninos>" niños
    And selecciono "<edad_ninos>" años para los niños
    Examples:
      | Destino | opcion                | fecha_inicio        | fecha_fin          | habitaciones | adultos | ninos | edad_ninos |
      | Cusco   | Ciudad de Cusco, Peru | 25 de marzo de 2026 | 4 de abril de 2026 | 1            | 2       | 1     | 5          |