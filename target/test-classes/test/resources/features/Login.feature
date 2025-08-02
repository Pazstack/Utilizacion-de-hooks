Feature: Login de usuario

  Scenario: Acceso exitoso con credenciales válidas
    Given el usuario está en la página de login
    When el usuario ingresa credenciales válidas
    Then el usuario accede al sistema