import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTestCases {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
driver.get("https://the-internet.herokuapp.com/login");

//Test Case1

        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("tomsmith");
        driver.findElement(By.xpath("//input[@type='password']")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.xpath("//button[@class='radius']")).click();
        String validMessage = driver.findElement(By.id("flash")).getText();
        if (validMessage.contains("You logged into a secure area!")) {
            System.out.println("Test Case 1 Passed - Valid Login");
        } else {
            System.out.println("Test Case 1 Failed - Valid Login");
        }
        driver.quit();

//TestCase2

        WebDriver driver1 = new ChromeDriver();
        driver1.manage().window().maximize();
        driver1.get("https://the-internet.herokuapp.com/login");
        driver1.findElement(By.xpath("//input[@type='text']")).sendKeys("wrongusername)");
        driver1.findElement(By.xpath("//input[@type='password']")).sendKeys("wrongpassword).");
        driver1.findElement(By.xpath("//button[@class='radius']")).click();
        String invalidMessage = driver1.findElement(By.id("flash")).getText();
        if (invalidMessage.contains("Your username is invalid!")) {
            System.out.println("Test Case 2 Passed - Invalid Login");
        } else {
            System.out.println("Test Case 2 Failed - Invalid Login");
        }
        driver1.quit();

        //TestCase3

        WebDriver driver2 = new ChromeDriver();
        driver2.manage().window().maximize();
        driver2.get("https://the-internet.herokuapp.com/login");
        driver2.findElement(By.id("username")).clear();
        driver2.findElement(By.id("password")).clear();
        driver2.findElement(By.xpath("//button[@class='radius']")).click();

        String emptyMessage = driver2.findElement(By.id("flash")).getText();

        if (emptyMessage.contains("Your username is invalid!")) {
            System.out.println("Test Case 3 Passed - Empty Fields");
        } else {
            System.out.println("Test Case 3 Failed - Empty Fields");
        }
        driver2.quit();
    }
}
