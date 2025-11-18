package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class PostPage {

    WebDriver driver;
    WebDriverWait wait;

    By likeButton = By.cssSelector("svg[aria-label='Like']");
    By postButton = By.xpath("//div[text()='Post']");

    public PostPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    public void likePost() throws InterruptedException {
        try { driver.findElement(likeButton).click(); } catch (Exception ignored) {}
        Thread.sleep(2000);
    }

    public void comment(String text) throws InterruptedException {
        By commentIcon = By.cssSelector("svg[aria-label='Comment']");

        
        try {
            wait.until(ExpectedConditions.elementToBeClickable(commentIcon)).click();
            Thread.sleep(1500);
        } catch (Exception ignored) {}

        
        String[] selectors = {
                "//div[@contenteditable='true']",
                "//textarea",
                "//*[@aria-label='Add a comment…']",
                "//*[@aria-label='Add a comment']"
        };

        WebElement commentBox = null;

        for (String sel : selectors) {
            try {
                commentBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(sel)));
                break;
            } catch (Exception ignored) {}
        }

        if (commentBox == null) {
            System.out.println("Comment box not found.");
            return;
        }

      
        commentBox.click();
        Thread.sleep(500);
        commentBox.sendKeys(text);
        Thread.sleep(800);

        
        commentBox.sendKeys(Keys.ENTER);
        Thread.sleep(2000);
    }
}
