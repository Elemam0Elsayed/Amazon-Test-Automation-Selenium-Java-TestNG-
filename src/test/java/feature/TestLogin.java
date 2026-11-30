
package feature;

import drivers.WebDriverFactory;
import locators.Login_locators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import util.ReadProrerties;

import java.time.Duration;

public class TestLogin extends Login_locators {

    // ===== URLs =====

    private static final String loginURL =
            "https://www.amazon.eg/ap/signin?openid.pape.max_auth_age=900&openid.return_to=https%3A%2F%2Fwww.amazon.eg%2Fgp%2Fyourstore%2Fhome%3Flanguage%3Den%26path%3D%252Fgp%252Fyourstore%252Fhome%26useRedirectOnSuccess%3D1%26signIn%3D1%26action%3Dsign-out%26ref_%3Dnav_AccountFlyout_top_flyout_signout&language=en&openid.assoc_handle=egflex&openid.mode=checkid_setup&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0";

    // ===== Test Data =====

    private static final String USER_PHONE = "+2001050379254";

    private static final String USER_PASSWORD =
            ReadProrerties.getProperty("validPass");

    private static final String NowAccount =
            "emamelsayed56@gmail.com";

    // ===== Variables =====

    WebDriver driver;
    private WebDriverWait wait;

    // ===== Reusable Methods =====

    private void loginInput(String email) {

        driver.findElement(Email_input).sendKeys(email);

        driver.findElement(login_button).click();
    }

    private void navigateToPasswordPage() {

        loginInput(USER_PHONE);
    }

    private void performSuccessfulLogin() {

        navigateToPasswordPage();

        driver.findElement(Password_input)
                .sendKeys(USER_PASSWORD);

        driver.findElement(Sign_in).click();
    }

    // ===== Setup =====

    @BeforeMethod
    public void setUp() {

        driver = WebDriverFactory.initDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(30)
        );

        driver.get(loginURL);
    }

    // ===== Invalid Test Cases =====

    @Test
    public void verifyLoginWithEmptyEmail() {

        loginInput("");

        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        EmptyEmailError
                )
        );

        Assert.assertTrue(
                errorMsg.isDisplayed(),
                "Error message is not displayed"
        );

        Assert.assertEquals(
                errorMsg.getText(),
                "Enter your mobile number or email",
                "Error message text is not as expected"
        );
    }

    @Test
    public void verifyLoginWithInvalidEmail() {

        loginInput("emam");

        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        InvalidEmailError
                )
        );

        Assert.assertTrue(errorMsg.isDisplayed(),
                "Error message is not displayed");

        Assert.assertEquals(
                errorMsg.getText(),
                "Invalid email address",
                "Error message text is not as expected"
        );
    }

    @Test
    public void verifyLoginWithInvalidPhoneNumber() {

        loginInput("11111111111");

        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        InvalidPhoneNumberError
                )
        );

        Assert.assertTrue(errorMsg.isDisplayed(),
                "Error message is not displayed");

        Assert.assertEquals(
                errorMsg.getText(),
                "Invalid mobile number",
                "Error message text is not as expected"
        );
    }

    @Test
    public void verifyLoginWithLongPhoneNumber() {

        loginInput(USER_PHONE + "111111111111111111");

        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        InvalidPhoneNumberError
                )
        );

        Assert.assertTrue(
                errorMsg.isDisplayed(),
                "Error message is not displayed"
        );

        Assert.assertEquals(
                errorMsg.getText(),
                "Invalid mobile number",
                "Error message text is not as expected"
        );
    }

    @Test
    public void verifyLoginWithShortPhoneNumber() {

        loginInput("011111");

        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        InvalidPhoneNumberError
                )
        );

        Assert.assertTrue(
                errorMsg.isDisplayed(),
                "Error message is not displayed"
        );

        Assert.assertEquals(
                errorMsg.getText(),
                "Invalid mobile number",
                "Error message text is not as expected"
        );
    }

    @Test
    public void verifyLoginWithUnregisteredEmail() {

        loginInput(NowAccount);

        WebElement passwordLabel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        UnregisteredEmailError
                )
        );

        Assert.assertTrue(
                passwordLabel.isDisplayed(),
                "Error message is not displayed"
        );

        Assert.assertEquals(
                passwordLabel.getText(),
                "Looks like you're new to Amazon",
                "Error message text is not as expected"
        );
    }

    @Test
    public void verifyLoginWithEmptyPassword() {

        navigateToPasswordPage();

        driver.findElement(Password_input).sendKeys("");

        driver.findElement(Sign_in).click();

        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        EmptyPasswordError
                )
        );

        Assert.assertTrue(
                errorMsg.isDisplayed(),
                "Error message is not displayed"
        );

        Assert.assertEquals(
                errorMsg.getText(),
                "Enter your password",
                "Error message text is not as expected"
        );
    }

    @Test
    public void verifyLoginWithInvalidPassword() {

        navigateToPasswordPage();

        driver.findElement(Password_input)
                .sendKeys("123333");

        driver.findElement(Sign_in).click();

        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        InvalidPasswordError
                )
        );

        Assert.assertTrue(
                errorMsg.isDisplayed(),
                "Error message is not displayed"
        );

        Assert.assertEquals(
                errorMsg.getText(),
                "Your password is incorrect",
                "Error message text is not as expected"
        );
    }

    // ===== Valid Test Cases =====

    @Test
    public void verifyConditionsOfUseLink() {

        driver.findElement(ConditionsOfUseLink).click();

        WebElement conditionsHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        ConditionsOfUseHeader
                )
        );

        Assert.assertTrue(
                conditionsHeader.isDisplayed(),
                "Conditions of Use header is not displayed"
        );

        Assert.assertEquals(
                conditionsHeader.getText(),
                "Conditions of Use & Sale",
                "Conditions of Use header text is not as expected"
        );
    }

    @Test
    public void verifyPrivacyNoticeLink() {

        driver.findElement(privacyNoticeLink).click();

        WebElement privacyHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        privacyNoticeHeader
                )
        );

        Assert.assertTrue(
                privacyHeader.isDisplayed(),
                "Privacy Notice header is not displayed"
        );

        Assert.assertEquals(
                privacyHeader.getText(),
                "Amazon Privacy Notice",
                "Privacy Notice header text is not as expected"
        );
    }

    @Test
    public void verifyLoginPageNavigatesToPasswordScreen() {

        loginInput(USER_PHONE);

        WebElement passwordLabel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        PasswordScreen
                )
        );

        Assert.assertTrue(
                passwordLabel.isDisplayed(),
                "Password label is not displayed"
        );

        Assert.assertEquals(
                passwordLabel.getText(),
                "Password",
                "Password label text is not as expected"
        );
    }

    @Test
    public void verifyLoginWithEmailWithSpaces() {

        loginInput("   emam@gmail.com   ");

        WebElement passwordLabel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        PasswordScreen
                )
        );

        Assert.assertTrue(
                passwordLabel.isDisplayed(),
                "Password label is not displayed"
        );

        Assert.assertEquals(
                passwordLabel.getText(),
                "Password",
                "Password label text is not as expected"
        );
    }

    @Test
    public void verifyLoginWithEmailCaseSensitivity() {

        loginInput("EMAM@GMAIL.COM");

        WebElement passwordLabel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        PasswordScreen
                )
        );

        Assert.assertTrue(
                passwordLabel.isDisplayed(),
                "Password label is not displayed"
        );

        Assert.assertEquals(
                passwordLabel.getText(),
                "Password",
                "Password label text is not as expected"
        );
    }

    @Test
    public void verifyForgotPasswordLink() {

        navigateToPasswordPage();

        driver.findElement(forgotPassword).click();

        WebElement assistanceHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        mPasswordAssistance
                )
        );

        Assert.assertTrue(
                assistanceHeader.isDisplayed(),
                "Password assistance header is not displayed"
        );

        Assert.assertEquals(
                assistanceHeader.getText(),
                "Password assistance",
                "Password assistance header text is not as expected"
        );
    }

    @Test
    public void verifySuccessfulLogin() {

        performSuccessfulLogin();

        WebElement accountName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        SuccessfulLogin
                )
        );

        Assert.assertTrue(
                accountName.getText().contains("Hello"),
                "Hello is not displayed"
        );

        Assert.assertTrue(
                accountName.getText().contains("Emam"),
                "Account name is not displayed"
        );
    }

    @Test
    public void verifyUserCanLogout() {

        performSuccessfulLogin();

        driver.findElement(accountMenu).click();

        WebElement signOutBtn = wait.until(
                ExpectedConditions.elementToBeClickable(signOut)
        );

        signOutBtn.click();

        WebElement signInHeader = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        mSignIn
                )
        );

        Assert.assertTrue(
                signInHeader.isDisplayed(),
                "Sign in header is not displayed"
        );

        Assert.assertEquals(
                signInHeader.getText(),
                "Sign in or create account",
                "Sign in header text is not as expected"
        );
    }

    // ===== Teardown =====

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {

        WebDriverFactory.quitDriver();
    }
}
