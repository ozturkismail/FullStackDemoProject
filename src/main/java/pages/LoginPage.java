package pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private final Page page;

    private final String usernameInput = "#username";
    private final String passwordInput = "#password";
    private final String loginButton = "button";
    private final String messageText = "#message";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void goTo(String baseUrl) {
        page.navigate(baseUrl);
    }

    public void login(String username, String password) {
        page.fill(usernameInput, username);
        page.fill(passwordInput, password);
        page.click(loginButton);
    }

    public String getMessage() {
        return page.textContent(messageText);
    }
}