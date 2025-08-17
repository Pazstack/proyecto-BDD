@Registro @SmokeTest
Feature: Registro de usuario

  # HU-001: Como usuario quiero registrarme para acceder a la plataforma

  Scenario: Registro exitoso
    Given el usuario está en la página de registro
    When completa el formulario con datos válidos
    Then debería ver un mensaje de confirmación

  @Registro @Outline
  Scenario Outline: Registro con múltiples datos válidos
    Given el usuario está en la página de registro
    When completa el formulario con nombre "<nombre>", email "<email>" y contraseña "<password>"
    Then debería ver un mensaje de confirmación

    Examples:
      | nombre | email             | password  |
      | Ana    | ana@mail.com      | clave123  |
      | Luis   | luis@mail.com     | 12345678  |
      | Paz    | paz@example.com   | abcdef12  |