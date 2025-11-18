package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProfilePage {

    WebDriver driver;
    WebDriverWait wait;

    By followButton = By.xpath("//header//button");
    By firstPost = By.xpath("(//a[contains(@href, '/p/')])[1]");

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    public void followIfRequired() throws InterruptedException {
        try {
            String txt = driver.findElement(followButton).getText();
            if (txt.equalsIgnoreCase("Follow")) {
                driver.findElement(followButton).click();
                Thread.sleep(4000);
            }
        } catch (Exception ignored) {}
    }

    public void openFirstPost() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(firstPost)).click();
        Thread.sleep(3000);
    }
}
