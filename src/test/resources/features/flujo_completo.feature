@orangehrm-regression
Feature: Flujo completo en OrangeHRM
  Como usuario del sistema OrangeHRM
  Quiero realizar operaciones clave de autenticación, gestión de empleados y cierre de sesión

  @login-exitoso
  Scenario: Login exitoso
    Given estoy en la página de login de OrangeHRM
    When ingreso el usuario "Admin"
    And ingreso la contraseña "admin123"
    And hago click en el botón Login
    Then debería ver el dashboard de OrangeHRM

  @buscar-empleado
  Scenario: Buscar empleado
    Given estoy logueado con usuario "Admin" y contraseña "admin123"
    When navego al módulo PIM
    And busco al empleado "John"
    Then debería ver resultados en la tabla de empleados

  @flujo-e2e
  Scenario: Flujo completo E2E
    Given estoy logueado con usuario "Admin" y contraseña "admin123"
    When navego al módulo PIM
    And busco al empleado "John"
    And hago click en logout
    Then debería retornar a la página de login