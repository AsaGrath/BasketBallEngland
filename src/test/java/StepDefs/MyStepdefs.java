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

import static org.junit.Assert.assertEquals;

public class MyStepdefs {

    private WebDriver driver;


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


  /*  @When("I enter {string} in the field firstName")
    public void iEnterInTheFieldFirstName(String firstName) {
        driver.findElement(By.id("member_firstname")).sendKeys(firstName);
    }

    @When("I enter {string} in the field lastName")
    public void iEnterInTheFieldLastName(String lastName) {
        driver.findElement(By.id("member_lastname")).sendKeys(lastName);
    }

    @When("I enter {string} in the field dateOfBirth")
    public void iEnterInTheFieldDateOfBirth(String date) {
        driver.findElement(By.className("custom-date")).sendKeys(date);
    }*/

  /*  @When("I enter {string} in the field email")
    public void iEnterInTheFieldEmail(String email) {
        driver.findElement(By.id("member_emailaddress")).sendKeys(email);
    }

    @When("I enter {string} in the field confirmEmail")
    public void iEnterInTheFieldConfirmEmail(String confirmEmail) {
        driver.findElement(By.id("member_confirmemailaddress")).sendKeys(confirmEmail);
    }*/


  /*  @When("I enter {string} in the field password")
    public void iEnterInTheFieldPassword(String password) {
        driver.findElement(By.id("signupunlicenced_password")).sendKeys(password);
    }

    @When("I enter {string} in the field confirmPassword")
    public void iEnterInTheFieldConfirmPassword(String confirmPassword) {
        driver.findElement(By.id("signupunlicenced_confirmpassword")).sendKeys(confirmPassword);
    }*/

    @When("I click in the box Terms and Conditions")
    public void iClickInTheBoxTermsAndConditions() {
        driver.findElement(By.cssSelector("[for='sign_up_25']")).click();
    }

    @When("I click in the box age over eighteen")
    public void iClickInTheBoxAgeOverEighteen() {
        driver.findElement(By.cssSelector("[for='sign_up_26']")).click();
    }


    @When("I click in the box Code of Ethics and Conduct")
    public void iClickInTheBoxCddeOfEthicsAndConduct() {
        driver.findElement(By.cssSelector("[for='fanmembersignup_agreetocodeofethicsandconduct']")).click();
    }

    @When("I click in the box Confirm and Join")
    public void iClickInTheBoxConfirmAndJoin() {
        driver.findElement(By.cssSelector("[value='CONFIRM AND JOIN']")).click();
    }

    @Then("I am on the page with title {string}")
    public void iAmOnThePageWithTitle(String expected) {
        String actual = driver.getTitle();
        assertEquals(expected, actual);
        System.out.println(expected);
        System.out.println(actual);
        //lägg till verifiering och kanske formulera om i så fall
    }

    @Then("I get a message {string}")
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
    }

    @Given("I have started {string}")
    public void iHaveStartedBrowser(String browser) {
        driver = new ChromeDriver();
    }

    @Given("I go to {string}")
    public void iGoToUrl(String url) {
        driver.get(url);
    }

    @After
    public void tearDown() {
        driver.quit();
    }

    @When("I enter {string} and {string}")
    public void iEnterEmailAndConfirmEmail(String email, String confirmEmail) {
        driver.findElement(By.id("member_emailaddress")).sendKeys(email);
        driver.findElement(By.id("member_confirmemailaddress")).sendKeys(confirmEmail);

    }

    @Given("I have started {string} and go to url {string}")
    public void iHaveStartedBrowserAndGoToUrl(String browser, String url) {
        if (browser.equals("Chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equals("Edge")) {
            driver = new EdgeDriver();
        } else {
            driver = new FirefoxDriver();
        }
        driver.get(url);

    }

    @Given("I enter date {string} in the field date of birth")
    public void iEnterDateInTheFieldDateOfBirth(String date) {
        driver.findElement(By.className("custom-date")).sendKeys(date);
    }

    @When("I enter {string} and {string} in the fields name")
    public void iEnterFirstNameAndLastNameInTheFields(String firstName, String lastName) {
        driver.findElement(By.id("member_firstname")).sendKeys(firstName);
        driver.findElement(By.id("member_lastname")).sendKeys(lastName);

    }
}



