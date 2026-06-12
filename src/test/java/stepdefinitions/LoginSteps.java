package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("que el usuario se encuentra en la página de Login")
    public void queElUsuarioSeEncuentraEnLaPaginaDeLogin() {
        loginPage.navegarALogin();
    }

    @When("ingresa el correo {string}")
    public void ingresaElCorreo(String correo) {
        loginPage.ingresarCorreo(correo);
    }

    @And("ingresa la contraseña {string}")
    public void ingresaLaContrasena(String password) {
        loginPage.ingresarPassword(password);
    }

    @And("hace clic en el botón Login")
    public void haceClicEnElBotonLogin() {
        loginPage.clickLogin();
    }

    @Then("debe visualizar el mensaje {string}")
    public void debeVisualizarElMensaje(String mensajeEsperado) {
        loginPage.validarMensajeLogin(mensajeEsperado);
    }
    @Then("debe visualizar el mensaje de login incorrecto {string}")
    public void debeVisualizarElMensajedeloginincorrecto(String mensajeEsperado) {
        loginPage.validarMensajeLoginIncorrecto(mensajeEsperado);
    }

    @And("debe acceder a la página principal")
    public void debeAccederALaPaginaPrincipal() {
        loginPage.validarPaginaPrincipal();
    }
}