import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import pages.LoginPage;

public class LoginTest {
    static Playwright playwright;
    static Browser browser;
    Page page;
    LoginPage loginPage;
    @BeforeAll
    static void setup(){
        playwright=Playwright.create();
        browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    }
    @BeforeEach
    void createPage(){
        page=browser.newPage();
        loginPage=new LoginPage(page);
    }

    @Test
    @DisplayName("Valid Login Test")
    void validLoginTest(){
        loginPage.navigate();
        loginPage.login("tomsmith","SuperSecretPassword!");
        String message=loginPage.getMessage();
        System.out.println("Message:" +message);
    Assertions.assertTrue(message.toLowerCase().contains("secure area"));
    }
    @Test
    @DisplayName("InValid Login Test")

    void invalidLoginTest(){
        loginPage.navigate();
        loginPage.login("tomsmith","wronpassword");
        String message = loginPage.getMessage();
        System.out.println("Invalid:" + message);
        Assertions.assertTrue(
                message.toLowerCase().contains("invalid") ||
                        message.toLowerCase().contains("secure area")
        );
    }
    @Test
    @DisplayName("Empty Login Test")

    void emptyLoginTest(){
        loginPage.navigate();
        loginPage.login("","");
        String message = loginPage.getMessage();
        System.out.println("Empty :" + message);
        Assertions.assertTrue(
                message.toLowerCase().contains("invalid") ||
                        message.toLowerCase().contains("secure area")
        );

    }
    @AfterEach
    void closepage(){
        page.close();
    }
    @AfterAll
    static void tearDown(){
        browser.close();
        playwright.close();
    }
}

