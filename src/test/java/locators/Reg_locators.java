package locators;

import org.openqa.selenium.By;

public class Reg_locators {
    // Locators
    public static By emailInput = By.id("ap_email_login");
    public static By buttonInput = By.className("a-button-input");
    public static By buttonCreate = By.className("a-button-input");
    public static By NumberInput = By.id("ap_phone_number");
    public static By userName = By.id("ap_customer_name");
    public static By Password = By.id("ap_password");
    public static By confPassword = By.id("ap_password_check");
    public static By continueButton = By.id("continue");
    // Error message locators
    public static By emptyEmailError = By.xpath("//*[@id='empty-claim-alert']/div/div");
    public static By invalidEmailError = By.xpath("//*[@id='invalid-email-alert']/div/div");
    public static By invalidNumberError = By.xpath("//*[@id=\"invalid-phone-alert\"]/div/div");
    public static By ExistingEmailError = By.xpath("//*[@class=\"a-box-inner a-padding-extra-large\"]//h1");
    public static By EmptyNameError = By.xpath("//*[@id=\"ap_customer_name_context_message_section\"]/div/div/div");
    public static By EmptyNumberError = By.xpath("//*[@id=\"ap_phone_number_context_message_section\"]/div/div/div");
    public static By invalidNumberFormatError = By.xpath("//*[@id='auth-phoneNumber-invalid-phone-alert']/div/div");
    public static By EmptyPasswordError = By.xpath("//*[@id=\"auth-password-missing-alert\"]/div/div");
    public static By invalidPasswordError = By.xpath("//*[@id=\"auth-password-invalid-password-alert\"]/div/div");
    public static By EmptyConfPasswordError = By.xpath("//*[@id=\"auth-passwordCheck-missing-alert\"]/div/div");
    public static By PasswordMismatchError = By.xpath("//*[@id=\"auth-password-mismatch-alert\"]/div/div");
    public static By validEmailMassage = By.xpath("//*[@id=\"intent-confirmation-container\"]/h1");

}
