import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class loginToNdosiWebSite {

    WebDriver driver;

    @BeforeClass
    public void setup() {

        // launching the browser
        driver = new ChromeDriver();
        //giving it time to load
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        // maximize the window
        driver.manage().window().maximize();


        //driver.get("https://ndosisimplifiedautomation.vercel.app");
    }
    @Test(priority = 1)
    public void launchHomePage() {

        // getting a website URL
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        // Verify homepage by checking if login button is displayed
        WebElement loginButton = driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]"));
        //confirms it’s visible
        Assert.assertTrue(loginButton.isDisplayed(), "Home page not loaded properly, Login button not found");

    }

    @Test(priority = 2)
    public void login() {
        // Navigate to login page
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();
        // Assert login page
        WebElement loginHeader = driver.findElement(By.xpath("//*[@id=\"login-heading\"]"));
        Assert.assertTrue(loginHeader.isDisplayed(), "Not on Login Page");

        // Enter email and password
        driver.findElement(By.id("login-email")).sendKeys("chtesting@gmail.com");
        driver.findElement(By.id("login-password")).sendKeys("@T1234567");

        // Click login button
        driver.findElement(By.xpath("//*[@id=\"login-submit\"]")).click();

        // Assert successful login

        // Locate the header using the XPath
        WebElement headerElement = driver.findElement(By.xpath("//*[@id='app-main-content']/section/div[1]/h2"));
        // Assert that the header text contains "Welcome"
        Assert.assertTrue(loginHeader.isDisplayed(), "Not on Login Page");


    }
    @Test(priority = 3)
    public void fillAutomationForm()  {

        // Navigate to Learn dropdown -> Learning Material
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/button/span[2]")).click();
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/div/button[2]/span[2]")).click();

        // Click on Web Automation Basic Form
        driver.findElement(By.xpath("//*[@id=\"tab-btn-password\"]")).click();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

        // Verify form page
        /////////////////////////////
        //WebElement formHeader = driver.findElement(By.xpath("//*[@id=\"page-title\"]"));
       // Assert.assertTrue(formHeader.isDisplayed(), "Not on the correct form");


        // Fill the form
        driver.findElement(By.id("name")).sendKeys("Churchill");
        driver.findElement(By.id("email")).sendKeys("chtesting@gmail.com");
        driver.findElement(By.id("age")).sendKeys("25");

        // Select Gender
        Select genderDropdown = new Select(driver.findElement(By.id("gender")));
        // Male selected
        genderDropdown.selectByVisibleText("Male");

        // Select Country
        Select countryDropdown = new Select(driver.findElement(By.id("country")));
        // South Africa selected
        countryDropdown.selectByVisibleText("South Africa");

        // Select Experience level
        Select experienceDropdown = new Select(driver.findElement(By.id("experience")));
        experienceDropdown.selectByVisibleText("Beginner (0-1 years)");

        // Click skills (checkboxes)
        driver.findElement(By.id("skill-testing")).click(); // replace with actual skill checkbox IDs
        driver.findElement(By.id("skill-selenium")).click();

        // Accept Terms & Conditions
        driver.findElement(By.id("terms")).click();

        // Submit form
        driver.findElement(By.xpath("//*[@id=\"submit-btn\"] ")).click();

    }
    @AfterClass
    public void tearDown() {
        if(driver != null) {
            driver.quit();
        }
    }

}