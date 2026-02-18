package steps;

import cucumber.api.java.en.And;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StepDef {
  WebDriver driver;

    @Given("User should navigate to the application")
    public void userShouldNavigateToTheApplication() {
       WebDriverManager.chromedriver().setup();
        driver=new ChromeDriver();
        driver.get("https://www.govmint.com/");
        driver.manage().window().maximize();
    }

    @And("User clicks on the login button")
    public void userClicksOnTheLoginButton() {
        driver.findElement(By.cssSelector("div[class='panel header'] a[aria-label='Sign In']")).click();
    }

    @And("User enter the username as karunakarans@grhombus.com")
    public void userEnterTheUsernameAsKarunakaransGrhombusCom() {
        driver.findElement(By.xpath("//input[@id='email']")).sendKeys("karunakarans@grhombus.com");
    }

    @And("User enter the passwrod as Karuna@{int}")
    public void userEnterThePasswrodAsKaruna(Integer int1) {
        driver.findElement(By.cssSelector("#password")).sendKeys("Karuna@2003");
    }

    @When("User clicks the login button")
    public void userClicksTheLoginButton() {
       driver.findElement(By.cssSelector("fieldset[class='fieldset login'] div[class='primary'] span")).click();
    }

    @Then("Login should be success")
    public void loginShouldBeSuccess() {
       System.out.println("Yes!!! Successfully Done");
       driver.quit();

    }

}
