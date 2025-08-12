package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import java.time.Duration;
import java.util.List;

/**
 * Clase base que contiene métodos comunes para todas las páginas
 * Implementa el patrón Page Object Model (POM)
 */
public class BasePage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    protected JavascriptExecutor jsExecutor;
    
    private static final int DEFAULT_TIMEOUT = 10;
    
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        this.actions = new Actions(driver);
        this.jsExecutor = (JavascriptExecutor) driver;
    }
    
    /**
     * Espera a que un elemento sea visible y lo devuelve
     */
    protected WebElement waitForElementToBeVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    /**
     * Espera a que un elemento sea clickeable y lo devuelve
     */
    protected WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    /**
     * Hace clic en un elemento después de esperar que sea clickeable
     */
    protected void clickElement(By locator) {
        WebElement element = waitForElementToBeClickable(locator);
        element.click();
    }
    
    /**
     * Escribe texto en un elemento después de limpiarlo
     */
    protected void sendText(By locator, String text) {
        WebElement element = waitForElementToBeVisible(locator);
        element.clear();
        element.sendKeys(text);
    }
    
    /**
     * Obtiene el texto de un elemento
     */
    protected String getText(By locator) {
        WebElement element = waitForElementToBeVisible(locator);
        return element.getText();
    }
    
    /**
     * Verifica si un elemento está presente
     */
    protected boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Verifica si un elemento está visible
     */
    protected boolean isElementVisible(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Scroll hasta un elemento
     */
    protected void scrollToElement(By locator) {
        WebElement element = driver.findElement(locator);
        jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
    }
    
    /**
     * Hace clic usando JavaScript
     */
    protected void clickElementByJS(By locator) {
        WebElement element = driver.findElement(locator);
        jsExecutor.executeScript("arguments[0].click();", element);
    }
    
    /**
     * Espera a que la página se cargue completamente
     */
    protected void waitForPageToLoad() {
        wait.until(webDriver -> jsExecutor.executeScript("return document.readyState").equals("complete"));
    }
    
    /**
     * Obtiene una lista de elementos
     */
    protected List<WebElement> getElements(By locator) {
        return driver.findElements(locator);
    }
    
    /**
     * Navega a una URL
     */
    protected void navigateToUrl(String url) {
        driver.get(url);
        waitForPageToLoad();
    }
    
    /**
     * Obtiene el título de la página
     */
    protected String getPageTitle() {
        return driver.getTitle();
    }
    
    /**
     * Obtiene la URL actual
     */
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    /**
     * Pausa la ejecución por un tiempo determinado (usar con moderación)
     */
    protected void pause(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
