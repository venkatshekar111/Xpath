package xpath;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_test {
    public static void main(String[] args) {
        // 1️⃣ Set up ChromeDriver path (if not using WebDriverManager)
        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");

        // 2️⃣ Create WebDriver instance
        WebDriver driver = new ChromeDriver();

        // 3️⃣ Open a webpage
        driver.get("https://www.google.com");

        // 4️⃣ Maximize window
        driver.manage().window().maximize();

        // 5️⃣ Locate element using XPath (Google search box)
        WebElement searchBox = driver.findElement(By.xpath("//textarea[@name='q']"));

        // 6️⃣ Perform an action
        searchBox.sendKeys("Selenium XPath example");

        // 7️⃣ Locate and click the search button using XPath
        WebElement searchButton = driver.findElement(By.xpath("(//input[@name='btnK'])[2]"));
        searchButton.click();

        // 8️⃣ Wait a few seconds to see results (optional)
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 9️⃣ Close browser
        driver.quit();
    }
}
