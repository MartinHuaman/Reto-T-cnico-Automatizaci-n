Feature: Login de Usuario

  Como usuario registrado
  Quiero iniciar sesión en Automation Exercise
  Para acceder a mi cuenta

  Background:
    Given que el usuario se encuentra en la página de Login
  @Login
  Scenario: Login exitoso con credenciales válidas
    When ingresa el correo "usuario.martin@gmail.com"
    And ingresa la contraseña "Password123"
    And hace clic en el botón Login
    Then debe visualizar el mensaje "Logged in as"
    And debe acceder a la página principal

  @Login
  Scenario: Login con contraseña incorrecta
    When ingresa el correo "usuario@test.com"
    And ingresa la contraseña "PasswordIncorrecto"
    And hace clic en el botón Login
    Then debe visualizar el mensaje de login incorrecto "Your email or password is incorrect!"

  @Login
  Scenario: Login con usuario inexistente
    When ingresa el correo "noexiste@test.com"
    And ingresa la contraseña "Password123"
    And hace clic en el botón Login
    Then debe visualizar el mensaje de login incorrecto "Your email or password is incorrect!"
