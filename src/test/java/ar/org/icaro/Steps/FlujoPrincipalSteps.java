package ar.org.icaro.Steps;

import ar.org.icaro.Runner.Hooks;
import ar.org.icaro.pages.DashboardPage;
import ar.org.icaro.pages.LoginPage;
import ar.org.icaro.pages.PIMPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class FlujoPrincipalSteps {

    LoginPage loginPage = new LoginPage(Hooks.driver);
    DashboardPage dashboardPage = new DashboardPage(Hooks.driver);
    PIMPage pimPage = new PIMPage(Hooks.driver);

    @Given("estoy en la página de login de OrangeHRM")
    public void estoyEnLaPaginaDeLogin() {
        loginPage.goTo();
        Assert.assertTrue(loginPage.isOnLoginPage(), "No se encuentra en la página de login");
    }

    @When("ingreso el usuario {string}")
    public void ingresoElUsuario(String user) {
        loginPage.enterUserName(user);
    }

    @And("ingreso la contraseña {string}")
    public void ingresoLaContrasena(String pass) {
        loginPage.enterPassword(pass);
    }

    @And("hago click en el botón Login")
    public void hagoClickEnElBotonLogin() {
        dashboardPage = loginPage.clickLogin();
    }

    @Then("debería ver el dashboard de OrangeHRM")
    public void deberiaVerElDashboard() {
        Assert.assertTrue(dashboardPage.isOnDashboard(), "El login falló o no redirigió al dashboard");
    }

    @Given("estoy logueado con usuario {string} y contraseña {string}")
    public void estoyLogueado(String user, String pass) {
        loginPage.goTo();
        dashboardPage = loginPage.loginAs(user, pass);
        Assert.assertTrue(dashboardPage.isOnDashboard(), "No se pudo iniciar sesión correctamente");
    }

    @When("navego al módulo PIM")
    public void navegoAlModuloPIM() {
        pimPage = dashboardPage.goToPIM();
        Assert.assertTrue(pimPage.isOnPIMPage(), "No se pudo navegar al módulo PIM");
    }

    @And("busco al empleado {string}")
    public void buscoAlEmpleado(String nombre) {
        pimPage.searchEmployeeByName(nombre);
    }

    @Then("debería ver resultados en la tabla de empleados")
    public void deberiaVerResultadosEnLaTablaDeEmpleados() {
        Assert.assertTrue(pimPage.hasResults() || !pimPage.isNoRecordsDisplayed(), "No se encontraron registros del empleado");
    }

    @And("hago click en logout")
    public void hagoClickEnLogout() {
        loginPage = dashboardPage.logout();
    }

    @Then("debería retornar a la página de login")
    public void deberiaRetornarALaPaginaDeLogin() {
        Assert.assertTrue(loginPage.isOnLoginPage(), "No se retornó correctamente a la página de login");
    }
}