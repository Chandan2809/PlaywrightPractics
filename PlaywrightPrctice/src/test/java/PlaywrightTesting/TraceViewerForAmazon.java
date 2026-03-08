package PlaywrightTesting;
	
	
	
	import java.nio.file.Paths;

import com.microsoft.playwright.*;
	import com.microsoft.playwright.options.*;
	

	public class TraceViewerForAmazon {
	  public static void main(String[] args) {
	    try (Playwright playwright = Playwright.create()) {
	      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
	        .setHeadless(false));
	      BrowserContext context = browser.newContext();
	      
	   // Start tracing before creating / navigating a page.
	      context.tracing().start(new Tracing.StartOptions()
	        .setScreenshots(true)
	        .setSnapshots(true)
	        .setSources(true));
	      
	      
	      Page page = context.newPage();
	      page.navigate("https://www.amazon.in/");
	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Mobiles")).click();
	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Mobile Broadband Devices")).click();
	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Amazon Basics 4G LTE Wireless")).first().click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add to cart").setExact(true)).click();
	      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("item in cart")).click();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Proceed to Buy Buy Amazon")).click();
	      
	      
	   // Stop tracing and export it into a zip archive.
	      context.tracing().stop(new Tracing.StopOptions()
	        .setPath(Paths.get("trace.zip")));
	      
	    }
	  }
	}


