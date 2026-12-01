import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class credentials {
    public static void main(String[] args) {
        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.github.com/login");
        driver.findElement(By.id("login_field")).sendKeys("navadeep20");
        driver.findElement(By.id("password")).sendKeys("Nava@2004");
        driver.findElement(By.name("commit")).submit();


    }
}