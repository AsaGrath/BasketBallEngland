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

    @Given("I have a new chrome window")
    public void iHaveANewChromeWindow() {
        driver = new ChromeDriver();
    }

    @Given("I navigate to {string}")
    public void iNavigateTo(String url) {
        driver.get(url);
    }

    @When("I enter registration details")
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
    }
//Ska kanske inte trycka ihop alla under samma when, enligt Staffan. Fundera på logisk uppdelning.
// Han sa något som liknade uppgiften på SauceDemo, att jag kan ha ett When I am logged in,
// men det blir ju också fel iom att uppgiften är att registrera användare

    @Then("I am on the page with title {string}")
    public void iAmOnThePageWithTitle(String expected) {
        String actual = driver.getTitle();
        assertEquals(expected, actual);
    }

    @After
    public void tearDown() {
        driver.close();
    }
}



