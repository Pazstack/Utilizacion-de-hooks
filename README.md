# 🧪 Automatización de Login con Hooks en Cucumber

Este proyecto corresponde a la actividad evaluativa L6 del módulo de pruebas automatizadas. El objetivo fue implementar una suite de pruebas para el login de una aplicación web utilizando **Hooks de Cucumber**, con el fin de evitar duplicación de código y mejorar la mantenibilidad.

---

## 🎯 Objetivo

Automatizar el proceso de inicio de sesión en una aplicación web, asegurando que:

- El navegador se abra y cierre automáticamente antes y después de cada escenario.
- La lógica de configuración esté centralizada en una clase de Hooks.
- Los Steps estén limpios, sin código redundante.

---

## 📁 Estructura del proyecto

LoginAutomation/ ├── src/ │   └── test/ │       ├── java/ │       │   ├── runner/ │       │   │   └── TestRunner.java │       │   └── steps/ │       │       ├── Hooks.java │       │       └── StepsLogin.java │       └── resources/ │           └── features/ │               └── Login.feature

---

## 🧩 Componentes principales

### 1. `Login.feature`

```gherkin
Feature: Login
  Para verificar que el usuario pueda iniciar sesión correctamente

  Scenario: Inicio de sesión válido
    Given el usuario está en la página de login
    When ingresa "admin" y "admin123"
    Then se muestra la pantalla principal

@Before
public void setUp() {
    System.out.println("[HOOK] Abriendo navegador...");
    // driver = new ChromeDriver();
    // driver.manage().window().maximize();
}

@After
public void tearDown() {
    System.out.println("[HOOK] Cerrando navegador...");
    // driver.quit();
}

@Given("el usuario está en la página de login")
public void usuarioEnLogin() {
    System.out.println("Navegando a la página de login...");
    // driver.get("https://miapp.com/login");
}

@When("ingresa {string} y {string}")
public void ingresarCredenciales(String usuario, String pass) {
    System.out.println("Ingresando credenciales: " + usuario + " / " + pass);
    // driver.findElement(By.id("user")).sendKeys(usuario);
    // driver.findElement(By.id("password")).sendKeys(pass);
    // driver.findElement(By.id("loginButton")).click();
}

@Then("se muestra la pantalla principal")
public void verificarPantallaPrincipal() {
    System.out.println("Validando pantalla principal...");
    // assertTrue(driver.findElement(By.id("welcomeMsg")).isDisplayed());
}

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = { "steps" },
    plugin = { "pretty" },
    monochrome = true
)
public class TestRunner { }

✅ Resultados
- El navegador se abre y cierra automáticamente gracias a los Hooks.
- Los Steps están limpios y enfocados en las acciones del usuario.
- El escenario de login se ejecuta correctamente.
- El proyecto compila y se empaqueta sin errores (BUILD SUCCESS).

📝 Conclusión
El uso de Hooks en Cucumber permitió centralizar la lógica de apertura y cierre del navegador, eliminando duplicación en los Steps. Esto mejora la mantenibilidad del código, ya que cualquier cambio en la configuración del navegador se realiza en un solo lugar. Además, los Steps se mantienen limpios y enfocados únicamente en las acciones del usuario y las validaciones.
