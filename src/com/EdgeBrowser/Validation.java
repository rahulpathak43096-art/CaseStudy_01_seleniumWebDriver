package com.EdgeBrowser;


import org.openqa.selenium.edge.EdgeDriver;

public class Validation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.edge.driver", "D:\\SeleniumCompleteProgramm\\CaseStudy_01_seleniumWebDriver\\EdgeBrowserJars\\msedgedriver.exe");
		EdgeDriver driver = new EdgeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.get("https://demo.opencart.com/");
		driver.get("https://www.bing.com");
		driver.get("https://www.freecrm.com/");

		
		String expectedUrl = "https://www.freecrm.com/";
        String actualUrl = driver.getCurrentUrl();

		

        if (actualUrl.equals(expectedUrl)) {
                System.out.println("Status: PASSED");
            } else {
                System.out.println("Status: FAILED");
            }
		
		String URL = driver.getCurrentUrl();
		System.out.println(URL);


	}

}
