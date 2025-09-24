import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.SQLOutput;

public class practice240925 {
    private WebDriver driver;

    @Before
    public void openBrowser(){
    System.setProperty("chromeDriver","src/test/chromeDriver/chromedriver.exe");
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    }

    @Test
    public void validateTitle(){
        driver.get("https://www.airbnb.es/");
        String pageTitle = driver.getTitle();
        System.out.println("This title is :" + pageTitle);

    }

;;    @After
    public void closeWindow(){
        if (driver != null){
            driver.close();
        }
    }



}
