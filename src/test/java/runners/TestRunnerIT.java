package runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Clase Runner de Cucumber con Serenity BDD para ejecutar las pruebas automatizadas
 * Configura la ejecución de los escenarios definidos en los archivos .feature
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/java/features",
    glue = {"steps", "hooks"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/html-report.html",
        "json:target/cucumber-reports/cucumber-report.json",
        "junit:target/cucumber-reports/cucumber-report.xml"
    },
    monochrome = true,
    snippets = io.cucumber.junit.CucumberOptions.SnippetType.CAMELCASE
)
public class TestRunnerIT {
    
    /*
     * Esta clase funciona como punto de entrada para ejecutar las pruebas de Cucumber con Serenity BDD.
     * 
     * Configuración explicada:
     * 
     * @RunWith(CucumberWithSerenity.class): Especifica que use el runner de Serenity
     * 
     * @CucumberOptions: Configuración de Cucumber
     * 
     * features: Especifica la ubicación de los archivos .feature
     *   - src/test/java/features: Ubicación de los archivos .feature
     * 
     * glue: Especifica los paquetes donde están las definiciones de pasos
     *   - steps: Paquete con las Step Definitions
     *   - hooks: Paquete con los Hooks de configuración
     * 
     * plugin: Define los reportes a generar
     *   - pretty: Salida formateada en consola
     *   - html: Reporte HTML estándar de Cucumber
     *   - json: Reporte JSON para integración con otras herramientas
     *   - junit: Reporte XML compatible con JUnit
     * 
     * monochrome: true - Salida de consola sin caracteres especiales ANSI
     * snippets: CAMELCASE - Genera snippets en formato camelCase
     * 
     * Serenity BDD Benefits:
     * - Reportes visuales más detallados y elegantes
     * - Capturas de pantalla automáticas
     * - Mejor tracking de pasos y acciones
     * - Reportes aggregados con métricas
     * - Integración con JIRA y otros ALMs
     * 
     * Para ejecutar las pruebas:
     * 1. Desde IDE: Ejecutar esta clase como JUnit Test
     * 2. Desde Maven: mvn clean verify
     * 3. Con navegador específico: mvn clean verify -Dwebdriver.driver=chrome
     * 
     * Navegadores soportados con Serenity:
     * - chrome (por defecto)
     * - firefox
     * - edge
     * - safari (en Mac)
     * 
     * Para generar reportes de Serenity:
     * mvn clean verify serenity:aggregate
     * 
     * Los reportes de Serenity se generan en:
     * target/site/serenity/index.html
     */
}
