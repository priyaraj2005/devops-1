package tests;

import utils.DriverFactory;
import pages.LoginPage;
import pages.SearchPage;
import pages.ProfilePage;
import pages.PostPage;
import org.openqa.selenium.WebDriver;

public class InstagramTest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = DriverFactory.getDriver();

        LoginPage login = new LoginPage(driver);
        SearchPage search = new SearchPage(driver);
        ProfilePage profile = new ProfilePage(driver);
        PostPage post = new PostPage(driver);

        login.goTo();
        login.login("SumitKumar", "Fakeid@12");

        search.searchProfile("cristiano"); 
        profile.followIfRequired();        
        profile.openFirstPost();            

        post.likePost();
        post.comment("Nice post!");

        DriverFactory.quitDriver();
    }
}
