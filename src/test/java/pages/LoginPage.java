package pages;

import hooks.Hooks;
import locator.LoginLocator;
import org.junit.jupiter.api.Assertions;

public class LoginPage extends BasePage {

    LoginLocator locator = new LoginLocator();

    public void navegarALogin() {

        Hooks.driver.get("https://automationexercise.com/login");
    }

    public void ingresarCorreo(String correo) {

        write(locator.txtEmail, correo);
    }

    public void ingresarPassword(String password) {

        write(locator.txtPassword, password);
    }

    public void clickLogin() {

        click(locator.btnLogin);
    }

    public void validarMensajeLogin(String mensajeEsperado) {

        String mensajeActual = getText(locator.lblLoggedIn);

        Assertions.assertTrue(
                mensajeActual.contains(mensajeEsperado),
                "No se encontró el mensaje esperado: " + mensajeEsperado
        );
    }

    public void validarMensajeLoginIncorrecto(String mensajeEsperado) {

        String mensajeActual = getText(locator.lblErrorLogin);

        Assertions.assertTrue(
                mensajeActual.contains(mensajeEsperado),
                "No se encontró el mensaje esperado: " + mensajeEsperado
        );
    }

    public void validarPaginaPrincipal() {

        String urlActual = hooks.Hooks.driver.getCurrentUrl();

        Assertions.assertEquals(
                "https://automationexercise.com/",
                urlActual,
                "No se redireccionó correctamente"
        );
    }
}