package stepDefinitions;

import Pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.io.FileInputStream;
import java.util.List;
import java.util.Properties;

import static org.junit.Assert.assertEquals;

public class LoginSteps {

    public static WebDriver driver;
    public static ChromeOptions chromeOptions;
    public static DesiredCapabilities capabilities;
    public static Properties properties;
    public static FileInputStream fis;
    public static String envurl;
    LoginPage loginPage;

    @Given("NPA User is on the login page")
    public void user_is_on_the_login_page() {
        try {
            System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
            capabilities = new DesiredCapabilities();
            chromeOptions = new ChromeOptions();
            capabilities.setCapability("build", "Handle Auth");
            chromeOptions.addArguments (new String[]{"--remote-allow-origins=*"});
            chromeOptions.addArguments(new String[]{"--incognito"});
            properties = new Properties();
            fis = new FileInputStream("resources/config.properties");
            properties.load(fis);
            envurl = properties.getProperty("DefaultUrl");
            driver = new ChromeDriver(chromeOptions);
            driver.manage().window().maximize();
            driver.get(envurl);
            loginPage = new LoginPage(driver,chromeOptions);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @When("User clicks on login button")
    public void user_clicks_login() {
        try {
            loginPage.clickNPALoginButton();
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            System.out.println(e.toString());
        }
    }


    @When("User enters valid {string}")
    public void userEntersValid(String usernamepassword) {
        try {
            String URL = driver.getCurrentUrl();
            String subURL = URL.substring(0, 8);
            String s = subURL+usernamepassword+"@"+URL.substring(8);
            driver.get(s);
            Thread.sleep(3000);
        }
        catch (Exception e)
        {
            System.out.println(e.toString());
        }
    }


    @Then("User {string} should logged in successfully")
    public void userShouldLoggedInSuccessfully(String usernamepassword) {
        try {
            List<WebElement> elements = loginPage.checkOperatorProfileMenu();
            if (elements.isEmpty()) {
                loginPage.takeScreenshot();
                LogEntries logEntries = loginPage.consoleLog();
                if (logEntries.getAll().isEmpty()) {
                    boolean isLoggedIn = false;
                    Assert.assertTrue("Login failed: Welcome message not displayed", isLoggedIn);
                    driver.quit();
                }

            }else
            {
                loginPage.clickOperatorProfileMenu();
                Thread.sleep(2000);
                String ProfileIcontxt = loginPage.getOperatorProfileText();
                // Split the string by colon
                String[] parts = usernamepassword.split(":");
                String beforeColon = parts[0];
                assertEquals(ProfileIcontxt, beforeColon);

            }
        }catch (Exception e)
        {
            System.out.println(e.toString());
        }
    }

    @When ("User click on log-off button")
    @Then("User should be logged out")
    public void userShouldBeLoggedOut() {
        loginPage.clickNPALogOffButton();
    }

    @And("User should close the browser")
    public void userShouldCloseTheBrowser() {
        driver.quit();
    }


}
