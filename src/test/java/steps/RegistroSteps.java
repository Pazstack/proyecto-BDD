package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class RegistroSteps {
    WebDriver driver = hooks.Hooks.driver;

    @Given("el usuario está en la página de registro")
    public void el_usuario_esta_en_la_pagina_de_registro() {
        driver.get("file:///C:/ProyectosBDD/ProyectoBDD/pagina-local/registro.html");
    }

    @When("completa el formulario con datos válidos")
    public void completa_el_formulario_con_datos_validos() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nombre"))).sendKeys("Paz");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))).sendKeys("paz@example.com");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password"))).sendKeys("123456");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("submit"))).click();
    }

    @When("completa el formulario con nombre {string}, email {string} y contraseña {string}")
    public void completa_el_formulario_parametrizado(String nombre, String email, String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nombre"))).sendKeys(nombre);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password"))).sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(By.id("submit"))).click();
    }

    @Then("debería ver un mensaje de confirmación")
    public void deberia_ver_un_mensaje_de_confirmacion() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement mensaje = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mensaje")));
        assert mensaje.getText().contains("Registro exitoso");
    }
}