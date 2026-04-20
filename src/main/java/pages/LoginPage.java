package pages;
import com.microsoft.playwright.Page;
public class LoginPage {
    Page page;
     public LoginPage(Page page){
         this.page=page;
     }
     String username="#username";
     String password="#password";
     String loginBtn = "button[type='submit']";
     String message = "#flash";

     public void navigate(){
         page.navigate("https://the-internet.herokuapp.com/login");

     }
     public void login(String user,String pass){
         page.fill(username,user);
         page.fill(password,pass);
         page.click(loginBtn);
     }
     public String getMessage(){
         return page.locator(message).textContent();
     }
}

