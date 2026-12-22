package StepDefs;

import io.cucumber.java.After;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class MyStepdefs {

    private WebDriver driver;

    @Given("I have started {string} and go to url {string}")
    public void iHaveStartedBrowserAndGoToUrl(String browser, String url) {
        if (browser.equals("Chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equals("Edge")) {
            driver = new EdgeDriver();
        }
        driver.get(url);
    }

    @Given("I enter date {string} in the field date of birth")
    public void iEnterDateInTheFieldDateOfBirth(String date) {
        sendKeys(By.className("custom-date"), date);
    }

    @When("I enter {string} and {string} in the fields name")
    public void iEnterFirstNameAndLastNameInTheFields(String firstName, String lastName) {
        sendKeys(By.id("member_firstname"), firstName);
        // driver.findElement(By.id("member_firstname")).sendKeys(firstName);
        sendKeys(By.id("member_lastname"), lastName);
        // driver.findElement(By.id("member_lastname")).sendKeys(lastName);

    }

    @When("I enter {string} and {string} in the fields email")
    public void iEnterEmailAndConfirmEmail(String email, String confirmEmail) {
        sendKeys(By.id("member_emailaddress"), email);
        //driver.findElement(By.id("member_emailaddress")).sendKeys(email);
        sendKeys(By.id("member_confirmemailaddress"), confirmEmail);
        // driver.findElement(By.id("member_confirmemailaddress")).sendKeys(confirmEmail);

    }


    @When("I enter {string} and {string} in the fields password")
    public void iEnterEmailAndConfirmEmailInTheFieldsPassword(String password, String confirmPassword) {
        sendKeys(By.id("signupunlicenced_password"), password);
        //  driver.findElement(By.id("signupunlicenced_password")).sendKeys(password);
        sendKeys(By.id("signupunlicenced_confirmpassword"), confirmPassword);
        //driver.findElement(By.id("signupunlicenced_confirmpassword")).sendKeys(confirmPassword);
    }


    @When("I have clicked in the boxes {string} {string} and {string}")
    public void iHaveClickedInTheBoxesTermsAgeAndCodeOfEthics(String terms, String age, String codeOfEthics) {
        if (terms.equals("clicked")) {
            click(By.cssSelector("[for='sign_up_25']"));
            //driver.findElement(By.cssSelector("[for='sign_up_25']")).click();
        }
        if (age.equals("clicked")) {
            click(By.cssSelector("[for='sign_up_26']"));
            // driver.findElement(By.cssSelector("[for='sign_up_26']")).click();
        }
        if (codeOfEthics.equals("clicked")) {
            click(By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']"));
            // driver.findElement(By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']")).click();
        }
    }

    @When("I click in the box Confirm and Join")
    public void iClickInTheBoxConfirmAndJoin() {
        click(By.cssSelector("[value='CONFIRM AND JOIN']"));

    }

    @Then("I am on the page with title {string}")
    public void iAmOnThePageWithTitle(String expected) {
        String actual = driver.getTitle();
        assertEquals(expected, actual);
        System.out.println(expected);
        System.out.println(actual);
    }

    @Then("I confirm that a membership number is displayed")
    public void iConfirmThatAMembershipNumberIsDisplayed() {
        String actual = driver.findElement(By.xpath("/html/body/div/div[2]/div/div/h5/following-sibling::h2")).getText();
        assertTrue(!actual.isEmpty());
        System.out.println(actual);


        // assertEquals(expected, actual);
        // System.out.println(expected);
        //System.out.println(actual);
    }

       /* /html/body/div/div[2]/div/div/h5
              /html/body/div/div[2]/div/div/h5
              /html/body/div/div[2]/div/div/h5/following-sibling::h2*/


    @Then("the {string} displays the error {string}")
    public void theFieldDisplaysTheErrorMessage(String field, String expected) {
        String actual = driver.findElement(By.cssSelector("field-validation-error[data-valmsg-for=" + field)).getText();
        assertEquals(expected, actual);
        System.out.println(expected);
        System.out.println(actual);
    }

    @After
    public void tearDown() {
        driver.quit();
    }


    private void click(By by) {
        (new WebDriverWait(driver, Duration.ofSeconds(10))).until(ExpectedConditions.
                elementToBeClickable(by));

        driver.findElement(by).click();
    }

    private void sendKeys(By by, String text) {
        (new WebDriverWait(driver, Duration.ofSeconds(10))).until(ExpectedConditions.visibilityOfElementLocated(by));

        driver.findElement(by).sendKeys(text);
    }


}







/*   @When("I enter registration details")
    public void i_enter_registration_details() {
        driver.findElement(By.className("custom-date")).sendKeys("10101990");
        driver.findElement(By.id("member_firstname")).sendKeys("Anders");
        driver.findElement(By.id("member_lastname")).sendKeys("Larsson");
        driver.findElement(By.id("member_emailaddress")).sendKeys("anderslarsson@mail.com");
        driver.findElement(By.id("member_confirmemailaddress")).sendKeys("anderslarsson@mail.com");
        driver.findElement(By.id("signupunlicenced_password")).sendKeys("abcd123!");
        driver.findElement(By.id("signupunlicenced_confirmpassword")).sendKeys("abcd123!");
        driver.findElement(By.cssSelector("[for='sign_up_25']")).click();
        driver.findElement(By.cssSelector("[for='sign_up_26']")).click();
        driver.findElement(By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']")).click();
        driver.findElement(By.cssSelector("[value='CONFIRM AND JOIN']")).click();
    }*/

 /*  @Then("I get a message {string}")
    public void iGetAMessage(String expected) {
        String actual = driver.findElement(By.cssSelector(".field-validation-error[data-valmsg-for='Surname']")).getText();
        assertEquals(expected, actual);
        System.out.println(expected);
        System.out.println(actual);

    }

    @Then("I get a error message {string}")
    public void iGetAErrorMessage(String expected) {
        String actual = driver.findElement(By.cssSelector(".field-validation-error[data-valmsg-for='ConfirmPassword']")).getText();
        assertEquals(expected, actual);
        System.out.println(expected);
        System.out.println(actual);
    }

    @Then("I get a faulty message {string}")
    public void iGetAFaultyMessage(String expected) {
        String actual = driver.findElement(By.cssSelector(".field-validation-error[data-valmsg-for='TermsAccept']")).getText();
        assertEquals(expected, actual);
        System.out.println(expected);
        System.out.println(actual);
    }*/




