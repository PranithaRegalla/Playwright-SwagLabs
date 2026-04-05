package PlaywrightProject;

import org.junit.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class SwaglabsPlaywrightProject {

	    Playwright playwright;
	    Browser browser;
	    Page page;

	    @BeforeMethod
	    public void setup() {

	        playwright = Playwright.create();
	        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	        page = browser.newPage();
	    }

	    @Test
	    public void swagLabsPurchaseTest() {

	        page.navigate("https://www.saucedemo.com/");

	        page.locator("#user-name").fill("standard_user");
	        page.locator("#password").fill("secret_sauce");
	        page.locator("#login-button").click();
	        System.out.println("Home page display");

	        page.locator("#add-to-cart-sauce-labs-backpack").click();
	        page.locator(".shopping_cart_link").click();
	        System.out.println("product is added in the cart and cart page opened!");

	        page.locator("#checkout").click();
	        System.out.println("check out page should display");

	        page.locator("#first-name").fill("Pranitha");
	        page.locator("#last-name").fill("Regalla");
	        page.locator("#postal-code").fill("505123");
	        page.locator("#continue").click();
	        System.out.println("checkout overview page should display");

	        page.locator("#finish").click();
	        System.out.println("Thank you for your order!");

	        page.locator("#react-burger-menu-btn").click();
	        page.waitForSelector("#logout_sidebar_link");
	        page.locator("#logout_sidebar_link").click();
	        System.out.println("login page display");
	    }

	    @AfterMethod
	    public void teardown() {

	        browser.close();
	        playwright.close();
	    }
	}
	