package PlaywrightTesting;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LocatorConcept {

	public static void main(String[] args) {
		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		//Locators
		
		BrowserContext browserContext = browser.newContext();
		Page page = browserContext.newPage();
		page.navigate("https://www2.hm.com/en_in/index.html");
		
		
		
//		// Single elements with single locator.
//		Locator loginBtn =page.locator("text= Login");
//		loginBtn.hover();
//		loginBtn.click();
		
		
		//Multi element with single locator:
		Locator contactSales = page.locator("text = BEAUTY").first(); //You can use like that for when get multi text for single element.
		contactSales.hover();
		contactSales.click();
		
		Locator loginbtn = page.locator("text = BEAUTY");
		int totalLogin = loginbtn.count();
		System.out.println(totalLogin);
		
		loginbtn.first().click();
		
		
		

	
		
	}

}
