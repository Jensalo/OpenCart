package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.core.Serenity;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.time.Duration;

/**
 * Clase Hook para manejar la configuración inicial y limpieza de los tests con Serenity BDD
 * Se ejecuta antes y después de cada escenario de Cucumber
 */
public class Hooks {
    
    private static WebDriver driver;
    private static final String BROWSER = System.getProperty("webdriver.driver", "chrome");
    private static final String BASE_URL = "http://opencart.abstracta.us/";
    private static final int IMPLICIT_WAIT = 10;
    
    /**
     * Configuración que se ejecuta antes de cada escenario
     */
    @Before
    public void configuracionInicial() {
        System.out.println("🚀 Iniciando configuración del navegador con Serenity BDD: " + BROWSER);
        inicializarNavegador();
        configurarNavegador();
        
        // Registrar el driver en Serenity
        Serenity.getWebdriverManager().setCurrentDriver(driver);
        
        navegarAPaginaPrincipal();
        System.out.println("✅ Configuración completada exitosamente");
    }
    
    /**
     * Limpieza que se ejecuta después de cada escenario
     */
    @After
    public void limpiezaFinal(Scenario scenario) {
        if (scenario.isFailed()) {
            System.out.println("❌ Escenario falló: " + scenario.getName());
            
            // Serenity toma automáticamente capturas, pero podemos tomar una adicional
            tomarCapturaDePantalla(scenario);
            
            // Registrar el fallo en Serenity
            Serenity.recordReportData().withTitle("Error Details")
                   .andContents("Scenario failed: " + scenario.getName());
        } else {
            System.out.println("✅ Escenario completado exitosamente: " + scenario.getName());
        }
        
        cerrarNavegador();
        System.out.println("🧹 Limpieza completada");
    }
    
    /**
     * Inicializa el navegador según la configuración
     */
    private void inicializarNavegador() {
        switch (BROWSER.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--disable-notifications");
                chromeOptions.addArguments("--disable-popup-blocking");
                chromeOptions.addArguments("--disable-infobars");
                chromeOptions.addArguments("--disable-dev-shm-usage");
                chromeOptions.addArguments("--no-sandbox");
                chromeOptions.addArguments("--remote-allow-origins=*");
                // Opciones para ignorar errores SSL/TLS
                chromeOptions.addArguments("--ignore-certificate-errors");
                chromeOptions.addArguments("--ignore-ssl-errors");
                chromeOptions.addArguments("--ignore-certificate-errors-spki-list");
                chromeOptions.addArguments("--ignore-certificate-errors-spki-list-known-hosts");
                chromeOptions.addArguments("--allow-running-insecure-content");
                chromeOptions.addArguments("--disable-web-security");
                chromeOptions.addArguments("--disable-features=VizDisplayCompositor");
                // Comentar la siguiente línea si se quiere ver el navegador
                // chromeOptions.addArguments("--headless");
                driver = new ChromeDriver(chromeOptions);
                break;
                
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
                
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;
                
            default:
                throw new IllegalArgumentException("Navegador no soportado: " + BROWSER);
        }
    }
    
    /**
     * Configura las propiedades del navegador
     */
    private void configurarNavegador() {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_WAIT));
        driver.manage().deleteAllCookies();
    }
    
    /**
     * Navega a la página principal de OpenCart
     */
    private void navegarAPaginaPrincipal() {
        driver.get(BASE_URL);
        System.out.println("🌐 Navegando a: " + BASE_URL);
        
        // Registrar en Serenity
        Serenity.recordReportData().withTitle("Navigation")
               .andContents("Navigated to: " + BASE_URL);
    }
    
    /**
     * Toma una captura de pantalla cuando falla un escenario
     */
    private void tomarCapturaDePantalla(Scenario scenario) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Captura de pantalla del error");
            System.out.println("📸 Captura de pantalla tomada para el escenario fallido");
        } catch (Exception e) {
            System.out.println("❌ Error al tomar captura de pantalla: " + e.getMessage());
        }
    }
    
    /**
     * Cierra el navegador y limpia los recursos
     */
    private void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
            driver = null;
            System.out.println("🔒 Navegador cerrado correctamente");
        }
    }
    
    /**
     * Método público para obtener la instancia del driver
     */
    public static WebDriver getDriver() {
        return driver;
    }
    
    /**
     * Método público para obtener la URL base
     */
    public static String getBaseUrl() {
        return BASE_URL;
    }
}
