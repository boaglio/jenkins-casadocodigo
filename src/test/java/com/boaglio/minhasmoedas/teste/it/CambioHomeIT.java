package com.boaglio.minhasmoedas.teste.it;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.boaglio.minhasmoedas.teste.core.AbstractSelenium;
import com.boaglio.minhasmoedas.teste.core.SeleniumUtils;
import com.boaglio.minhasmoedas.teste.core.Site;

public class CambioHomeIT  extends AbstractSelenium  {

	@Test
	public void testaTitle() {

		WebDriver driver = getDriver();
		String url = SeleniumUtils.site+Site.cambio.value();

		System.out.println("Testando "+url);

		driver.get(url);

		Assertions.assertTrue(driver.getPageSource().contains(
				Site.homeTitle.value()));

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		Assertions.assertTrue(driver.getPageSource().contains(Site.cambioValidation1.value()));
		Assertions.assertTrue(driver.getPageSource().contains(Site.cambioValidation2.value()));

		SeleniumUtils.tiraScreenshot(this.getClass().getSimpleName(), driver);

		driver.quit();
	}
}