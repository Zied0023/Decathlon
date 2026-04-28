package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDef {
	@Given("utilisateur est sur Homepage")
	public void utilisateur_est_sur_homepage() throws Exception {
		Config.driver = new ChromeDriver();
		Config.maximizeWindow();
		Config.driver.get(Utils.getProperty("homeDecathlonURL"));


	}
	@When("utilisateur clique sur lenu {string} et sous menu {string}")
	public void utilisateur_clique_sur_lenu_et_sous_menu(String menuName, String submenuName) {
		HomePage page = new HomePage();
		page.clickOnMenu(menuName, submenuName);


	}
	@Then("utilisateur est sur la page {string}")
	public void utilisateur_est_sur_la_page(String submenuName) {
		HomePage page = new HomePage();
		page.verifProd(submenuName);


	}

}
