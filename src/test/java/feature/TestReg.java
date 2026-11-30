package feature;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import drivers.WebDriverFactory;

public class TestReg extends locators.Reg_locators {

    // ─── URLs ────────────────────────────────────────────────────────────────
    private static final String regURL="https://www.amazon.eg/-/en/ap/register?openid.return_to=https%3A%2F%2Fwww.amazon.eg%2Fs%2F%3F_encoding%3DUTF8%26adgrpid%3D190660480051%26hvadid%3D772656707212%26hvdev%3Dc%26hvdvcmdl%3D%26hvlocint%3D%26hvlocphy%3D9112500%26hvnetw%3Dg%26hvpone%3D%26hvpos%3D%26hvptwo%3D%26hvqmt%3De%26hvrand%3D7552809043687438887%26hvtargid%3Dkwd-10573980%26hydadcr%3D28201_2360448%26ie%3DUTF8%26index%3Daps%26keywords%3Damazon%26language%3Dar_AE%26mcid%3Dcf678a1eb6c03c73b03e5db2033f993d%26ref%3Dpd_sl_7q4llg11iy_e%26tag%3Dtxtgostddear-21%26ref_%3Dnav_newcust&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=egflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0";


    private static final String NowAccount = "emamemelsayed@gmail.com";
    private static final String USER_PHONE    = "+2001050379254";

    private WebDriver driver;
    private WebDriverWait wait;


    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.initDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        driver.get(regURL);
    }

    public void loginStep1(String email) {

        driver.findElement(emailInput).sendKeys(email);

        driver.findElement(buttonInput).click();

    }
    public void goToRegistrationStep2() {
        driver.findElement(emailInput).sendKeys(NowAccount);
        driver.findElement(continueButton).click();
        driver.findElement(buttonCreate).click();
    }
    public void fillRegistrationStep2(String phone, String name, String password, String confirmPassword) {

        driver.findElement(NumberInput).sendKeys(phone);
        driver.findElement(userName).sendKeys(name);
        driver.findElement(Password).sendKeys(password);
        driver.findElement(confPassword).sendKeys(confirmPassword);

        driver.findElement(continueButton).click();
    }

    //================invalid register=============================================================
    @Test
    public void verifyRegisterWithoutData() {
        loginStep1("");
        WebElement errorMsg = driver.findElement(emptyEmailError);
        Assert.assertTrue(errorMsg.isDisplayed(), "Error message is not displayed");
        Assert.assertEquals("Enter your mobile number or email", errorMsg.getText()," Error message text does not match");
    }

    @Test
    public void verifyInvalidEmailRegister() {
        loginStep1("emam");

        WebElement errorMsg = driver.findElement(invalidEmailError);
        Assert.assertTrue(errorMsg.isDisplayed()," Error message is not displayed");
        Assert.assertEquals("Invalid email address", errorMsg.getText()," Error message text does not match");
    }

    @Test
    public void verifyInvalidNumberRegister() {

        loginStep1("0102520");
        WebElement errorMsg =wait.until(ExpectedConditions.visibilityOfElementLocated(invalidNumberError));

        Assert.assertTrue(errorMsg.isDisplayed()," Error message is not displayed");
        Assert.assertEquals("Invalid mobile number", errorMsg.getText()," Error message text does not match");
    }

    @Test
    public void verifyExistingEmailRegister() {
        loginStep1(USER_PHONE);

        WebElement errorMsg = driver.findElement(ExistingEmailError);
        Assert.assertTrue(errorMsg.isDisplayed()," Error message is not displayed");
        Assert.assertEquals("Sign in", errorMsg.getText()," Error message text does not match");
    }

    @Test
    public void verifyEmptyNameRegPage2() {
        goToRegistrationStep2();
        fillRegistrationStep2("010000000", "", "Elemam123", "Elemam123");
        WebElement errorMsg = driver.findElement(EmptyNameError);
        Assert.assertTrue(errorMsg.isDisplayed()," Error message is not displayed");
        Assert.assertEquals("Enter your name", errorMsg.getText()," Error message text does not match");
    }

    @Test
    public void verifyEmptyNumberRegPage2() {

        goToRegistrationStep2();
        fillRegistrationStep2("", "Elemam", "Elemam123", "Elemam123");

        WebElement errorMsg = driver.findElement(EmptyNumberError);

        Assert.assertTrue(errorMsg.isDisplayed()," Error message is not displayed");
        Assert.assertEquals("Enter mobile number", errorMsg.getText()," Error message text does not match");
    }


    @Test
    public void verifyInvalidNumberFormatRegPage2() {

        goToRegistrationStep2();
        fillRegistrationStep2("abcde", "Elemam", "Elemam123", "Elemam123");

        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(invalidNumberFormatError));

        Assert.assertTrue(errorMsg.isDisplayed()," Error message is not displayed");
        Assert.assertEquals("Invalid mobile number", errorMsg.getText()," Error message text does not match");
    }

    @Test
    public void verifyEmptyPasswordRegPage2() {

        goToRegistrationStep2();
        fillRegistrationStep2("010000000", "Elemam", "", "Elemam123");

        WebElement errorMsg = driver.findElement(EmptyPasswordError);

        Assert.assertTrue(errorMsg.isDisplayed()," Error message is not displayed");
        Assert.assertEquals("Enter your password", errorMsg.getText()," Error message text does not match");
    }

    @Test
    public void verifyPasswordLessThan6CharsPage2() {

        goToRegistrationStep2();
        fillRegistrationStep2("010000000", "Elemam", "Elem", "Elem");

        WebElement errorMsg = driver.findElement(invalidPasswordError);

        Assert.assertTrue(errorMsg.isDisplayed()," Error message is not displayed");
        Assert.assertEquals("Passwords must be at least 6 characters.", errorMsg.getText()," Error message text does not match");
    }

    @Test
    public void verifyEmptyConfPasswordRegPage2() {

        goToRegistrationStep2();
        fillRegistrationStep2("010000000", "Elemam", "Elemam123", "");

        WebElement errorMsg = driver.findElement(EmptyConfPasswordError);

        Assert.assertTrue(errorMsg.isDisplayed()," Error message is not displayed");
        Assert.assertEquals("Type your password again", errorMsg.getText()," Error message text does not match");
    }

    @Test
    public void PasswordMismatchRegPage2() {

        goToRegistrationStep2();
        fillRegistrationStep2("010000000", "Elemam", "Elemam123", "Elemam321");

        WebElement errorMsg = driver.findElement(PasswordMismatchError);

        Assert.assertTrue(errorMsg.isDisplayed()," Error message is not displayed");
        Assert.assertEquals("Passwords must match", errorMsg.getText()," Error message text does not match");
    }

    //===============Valid Email register=============================================================
    @Test
    public void validEmailRegister() {
        loginStep1(NowAccount);

        WebElement mass_conf = driver.findElement(validEmailMassage);
        Assert.assertTrue(mass_conf.isDisplayed()," Error message is not displayed");
        Assert.assertEquals("Looks like you're new to Amazon", mass_conf.getText()," Error message text does not match");

    }


    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        WebDriverFactory.quitDriver();
    }

}
