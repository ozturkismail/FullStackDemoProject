import base.BaseTest;
import config.ConfigManager;
import org.junit.jupiter.api.Test;
import pages.LoginPage;
import org.junit.jupiter.api.Tag;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    @Tag("smoke")
    void successfulLoginTest() {
        LoginPage loginPage = new LoginPage(page);

        loginPage.goTo(ConfigManager.getBaseUrl());
        loginPage.login("admin", "1234");

        String message = loginPage.getMessage();
        assertTrue(message.contains("Successful"));
    }

    @Test
    @Tag("regression")
    void unsuccessfulLoginTest() {
    LoginPage loginPage = new LoginPage(page);

    loginPage.goTo(ConfigManager.getBaseUrl());
    loginPage.login("admin", "wrongpassword");

    String message = loginPage.getMessage();
    assertTrue(message.contains("Failed"));
}
}