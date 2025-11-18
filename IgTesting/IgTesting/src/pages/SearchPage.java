package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;

    By searchIcon = By.cssSelector("svg[aria-label='Search']");
    By searchInput = By.xpath("//input[contains(@placeholder,'Search') or @aria-label='Search input']");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    public void searchProfile(String username) throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(searchIcon)).click();
        Thread.sleep(1500);

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.clear();
        input.sendKeys(username);
        Thread.sleep(2500);

        
        List<WebElement> results = driver.findElements(By.xpath("//a[contains(@href, '/" + username.toLowerCase() + "/')]"));


        if (!results.isEmpty()) {
            results.get(0).click();
            Thread.sleep(4000);
            return;
        }

        List<WebElement> anyResults = driver.findElements(By.xpath("//div[@role='none']//a"));
        if (!anyResults.isEmpty()) {
            anyResults.get(0).click();
            Thread.sleep(4000);
            return;
        }

        throw new RuntimeException("Profile not found in search results");
    }
}
