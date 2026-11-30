package locators;

import org.openqa.selenium.By;

public class Login_locators {
    // ─── Locators ────────────────────────────────────────────────────────────

    public static By Email_input = By.id("ap_email_login");
    public static By Password_input = By.id("ap_password");
    public static By login_button = By.cssSelector("span > input");
    public static  By Sign_in = By.id("signInSubmit");
    public static  By forgotPassword =By.id("auth-fpp-link-bottom");
    public static By mPasswordAssistance = By.xpath("//*[@name=\"forgotPassword\"]//h1");
    public static  By ConditionsOfUseLink =By.xpath("//p[@class=\"a-spacing-top-medium a-size-small legal-text\"]//a[1]");
    public static By ConditionsOfUseHeader = By.xpath("//*[@class=\"help-content\"]//h1");
    public static By privacyNoticeLink =By.xpath("//p[@class=\"a-spacing-top-medium a-size-small legal-text\"]//a[2]");
    public static By privacyNoticeHeader = By.xpath("//*[@class=\"help-content\"]//h1");
    public static By accountMenu= By.id("nav-hamburger-menu");
    public static By signOut = By.xpath("//a[text()='Sign Out']");
    public static By mSignIn =By.xpath("//*[@class=\"a-section a-spacing-none\"]//h1");
    public static By PasswordScreen = By.xpath("//label[@class=\"a-form-label\"]");
    //Error Messages
    public static By EmptyEmailError = By.xpath("//*[@id=\"empty-claim-alert\"]/div/div");
    public static By InvalidEmailError = By.xpath("//*[@id=\"invalid-email-alert\"]/div/div");
    public static By InvalidPhoneNumberError = By.xpath("//*[@id=\"invalid-phone-alert\"]/div/div");
    public static   By UnregisteredEmailError = By.xpath("//*[@id=\"intent-confirmation-container\"]/h1");
    public static  By EmptyPasswordError = By.xpath("//*[@id=\"auth-password-missing-alert\"]/div/div");
    public static   By InvalidPasswordError = By.xpath("//*[@id=\"auth-error-message-box\"]/div/div");

    public static By SuccessfulLogin = By.id("nav-link-accountList-nav-line-1");
}
