package locator;

import org.openqa.selenium.By;

public class LoginLocator {

    public By txtEmail = By.xpath("//input[@data-qa='login-email']");

    public By txtPassword = By.xpath("//input[@data-qa='login-password']");

    public By btnLogin = By.xpath("//button[@data-qa='login-button']");

    public By lblLoggedIn = By.xpath("//a[contains(text(),'Logged in as')]");
    public By lblErrorLogin = By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");
}