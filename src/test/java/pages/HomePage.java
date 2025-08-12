package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.BasePage;
import java.time.Duration;
import java.util.List;

/**
 * Página de inicio de OpenCart - Implementación del patrón Page Object Model
 * Contiene los localizadores y métodos para interactuar con la página principal
 */
public class HomePage extends BasePage {
    
    // Localizadores de elementos en la página
    private final By logoTienda = By.xpath("//h1/a[contains(text(),'Your Store')]");
    private final By contadorCarrito = By.id("cart-total");
    private final By botonCarrito = By.xpath("//button[@data-toggle='dropdown' and contains(@class,'btn-inverse')]");
    private final By enlaceViewCart = By.xpath("//a[contains(@href, 'route=checkout/cart')]//strong[contains(text(), 'View Cart')]");
    private final By botonCheckout = By.xpath("//a[contains(@href, 'route=checkout/checkout') and contains(@class, 'btn-primary')]");
    private final By radioGuestCheckout = By.xpath("//input[@type='radio' and @name='account' and @value='guest']");
    private final By labelGuestCheckout = By.xpath("//label[contains(text(), 'Guest Checkout')]");
    private final By botonContinue = By.id("button-account");
    
    // Localizadores para el formulario de checkout
    private final By inputFirstName = By.id("input-payment-firstname");
    private final By inputLastName = By.id("input-payment-lastname");
    private final By inputEmail = By.id("input-payment-email");
    private final By inputTelephone = By.id("input-payment-telephone");
    private final By inputCompany = By.id("input-payment-company");
    private final By inputAddress1 = By.id("input-payment-address-1");
    private final By inputAddress2 = By.id("input-payment-address-2");
    private final By inputCity = By.id("input-payment-city");
    private final By inputPostcode = By.id("input-payment-postcode");
    private final By selectCountry = By.id("input-payment-country");
    private final By selectZone = By.id("input-payment-zone");
    private final By checkboxShippingAddress = By.xpath("//input[@type='checkbox' and @name='shipping_address']");
    private final By botonGuestContinue = By.id("button-guest");
    private final By botonShippingMethodContinue = By.id("button-shipping-method");
    private final By checkboxTerminosCondiciones = By.name("agree");
    private final By botonPaymentMethodContinue = By.id("button-payment-method");
    private final By botonConfirmarOrden = By.id("button-confirm");
    private final By mensajeOrdenExitosa = By.xpath("//h1[text()='Your order has been placed!']");
    
    private final By mensajeCarritoVacio = By.xpath("//p[contains(text(),'Your shopping cart is empty!')]");
    
    // Localizadores de productos destacados
    private final By seccionProductosDestacados = By.xpath("//h3[text()='Featured']");
    private final By productosDestacados = By.xpath("//div[@class='product-layout col-lg-3 col-md-3 col-sm-6 col-xs-12']");
    
    // Localizadores específicos para productos (usando onclick con IDs)
    private final By botonAgregarMacBook = By.xpath("//button[@onclick=\"cart.add('43');\"]");
    private final By botonAgregarIPhone = By.xpath("//button[@onclick=\"cart.add('40');\"]");
    private final By botonAgregarAppleCinema = By.xpath("//button[@onclick=\"cart.add('42');\"]");
    private final By botonAgregarCanonEOS = By.xpath("//button[@onclick=\"cart.add('30');\"]");
    
    // Localizadores para nombres de productos
    private final By nombreMacBook = By.xpath("//h4/a[contains(text(),'MacBook')]");
    private final By nombreIPhone = By.xpath("//h4/a[contains(text(),'iPhone')]");
    private final By nombreAppleCinema = By.xpath("//h4/a[contains(text(),'Apple Cinema 30')]");
    private final By nombreCanonEOS = By.xpath("//h4/a[contains(text(),'Canon EOS 5D')]");
    
    // Localizadores para precios de productos
    private final By precioMacBook = By.xpath("//h4/a[contains(text(),'MacBook')]/../..//p[@class='price']");
    private final By precioIPhone = By.xpath("//h4/a[contains(text(),'iPhone')]/../..//p[@class='price']");
    
    // Constructor
    public HomePage(WebDriver driver) {
        super(driver);
    }
    
    /**
     * Verifica que la página de inicio esté cargada correctamente
     */
    public boolean esPaginaDeInicioVisible() {
        try {
            waitForElementToBeVisible(logoTienda);
            waitForElementToBeVisible(seccionProductosDestacados);
            return isElementVisible(logoTienda) && isElementVisible(seccionProductosDestacados);
        } catch (Exception e) {
            System.out.println("❌ Error al verificar página de inicio: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtiene el texto del contador del carrito
     */
    public String obtenerContadorCarrito() {
        try {
            return getText(contadorCarrito);
        } catch (Exception e) {
            System.out.println("❌ Error al obtener contador del carrito: " + e.getMessage());
            return "";
        }
    }
    
    /**
     * Verifica si el carrito está vacío
     */
    public boolean estaCarritoVacio() {
        try {
            clickElement(botonCarrito);
            pause(1); // Pausa breve para que aparezca el dropdown
            return isElementVisible(mensajeCarritoVacio);
        } catch (Exception e) {
            System.out.println("❌ Error al verificar si el carrito está vacío: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Agrega MacBook al carrito
     */
    public void agregarMacBookAlCarrito() {
        try {
            System.out.println("🛒 Agregando MacBook al carrito...");
            scrollToElement(botonAgregarMacBook);
            clickElement(botonAgregarMacBook);
            pause(2); // Pausa para que se procese la adición
            System.out.println("✅ MacBook agregado al carrito");
        } catch (Exception e) {
            System.out.println("❌ Error al agregar MacBook al carrito: " + e.getMessage());
            throw new RuntimeException("No se pudo agregar MacBook al carrito", e);
        }
    }
    
    /**
     * Agrega iPhone al carrito
     */
    public void agregarIPhoneAlCarrito() {
        try {
            System.out.println("🛒 Agregando iPhone al carrito...");
            scrollToElement(botonAgregarIPhone);
            clickElement(botonAgregarIPhone);
            pause(2); // Pausa para que se procese la adición
            System.out.println("✅ iPhone agregado al carrito");
        } catch (Exception e) {
            System.out.println("❌ Error al agregar iPhone al carrito: " + e.getMessage());
            throw new RuntimeException("No se pudo agregar iPhone al carrito", e);
        }
    }
    
    /**
     * Agrega Apple Cinema 30" al carrito
     */
    public void agregarAppleCinemaAlCarrito() {
        try {
            System.out.println("🛒 Agregando Apple Cinema 30\" al carrito...");
            scrollToElement(botonAgregarAppleCinema);
            clickElement(botonAgregarAppleCinema);
            pause(2); // Pausa para que se procese la adición
            System.out.println("✅ Apple Cinema 30\" agregado al carrito");
        } catch (Exception e) {
            System.out.println("❌ Error al agregar Apple Cinema al carrito: " + e.getMessage());
            throw new RuntimeException("No se pudo agregar Apple Cinema al carrito", e);
        }
    }
    
    /**
     * Agrega Canon EOS 5D al carrito
     */
    public void agregarCanonEOSAlCarrito() {
        try {
            System.out.println("🛒 Agregando Canon EOS 5D al carrito...");
            scrollToElement(botonAgregarCanonEOS);
            clickElement(botonAgregarCanonEOS);
            pause(2); // Pausa para que se procese la adición
            System.out.println("✅ Canon EOS 5D agregado al carrito");
        } catch (Exception e) {
            System.out.println("❌ Error al agregar Canon EOS al carrito: " + e.getMessage());
            throw new RuntimeException("No se pudo agregar Canon EOS al carrito", e);
        }
    }
    
    /**
     * Verifica si un producto específico está visible en la página
     */
    public boolean esProductoVisible(String nombreProducto) {
        try {
            By localizadorProducto;
            switch (nombreProducto.toLowerCase()) {
                case "macbook":
                    localizadorProducto = nombreMacBook;
                    break;
                case "iphone":
                    localizadorProducto = nombreIPhone;
                    break;
                case "apple cinema":
                case "apple cinema 30":
                    localizadorProducto = nombreAppleCinema;
                    break;
                case "canon eos":
                case "canon eos 5d":
                    localizadorProducto = nombreCanonEOS;
                    break;
                default:
                    System.out.println("❌ Producto no reconocido: " + nombreProducto);
                    return false;
            }
            
            return isElementVisible(localizadorProducto);
        } catch (Exception e) {
            System.out.println("❌ Error al verificar visibilidad del producto: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Obtiene la cantidad de productos en el carrito desde el contador
     */
    public int obtenerCantidadProductosEnCarrito() {
        try {
            String textoContador = obtenerContadorCarrito();
            // Extrae el número del texto "X item(s) - $Y.YY"
            String[] partes = textoContador.split(" ");
            if (partes.length > 0) {
                return Integer.parseInt(partes[0]);
            }
            return 0;
        } catch (Exception e) {
            System.out.println("❌ Error al obtener cantidad de productos: " + e.getMessage());
            return 0;
        }
    }
    
    /**
     * Verifica que el contador del carrito muestre la cantidad correcta
     */
    public boolean verificarCantidadEnCarrito(int cantidadEsperada) {
        try {
            int cantidadActual = obtenerCantidadProductosEnCarrito();
            boolean esCorrecta = cantidadActual == cantidadEsperada;
            
            if (esCorrecta) {
                System.out.println("✅ Cantidad en carrito correcta: " + cantidadActual);
            } else {
                System.out.println("❌ Cantidad incorrecta. Esperada: " + cantidadEsperada + 
                                 ", Actual: " + cantidadActual);
            }
            
            return esCorrecta;
        } catch (Exception e) {
            System.out.println("❌ Error al verificar cantidad en carrito: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Visualiza el contenido del carrito haciendo clic en el enlace "View Cart"
     */
    public boolean visualizarCarrito() {
        try {
            System.out.println("👀 Haciendo clic en el botón del carrito para desplegarlo...");
            
            // Primero hacer clic en el botón del carrito para abrir el dropdown
            waitForElementToBeVisible(botonCarrito);
            clickElement(botonCarrito);
            
            // Esperar un poco para que se despliegue el contenido del carrito
            pause(2);
            
            System.out.println("👀 Haciendo clic en 'View Cart' para ver el carrito completo...");
            
            // Ahora hacer clic en el enlace "View Cart"
            waitForElementToBeVisible(enlaceViewCart);
            clickElement(enlaceViewCart);
            
            // Esperar a que cargue la página del carrito
            pause(3);
            
            // Verificar que estamos en la página del carrito
            String urlActual = getCurrentUrl();
            if (urlActual.contains("route=checkout/cart")) {
                System.out.println("✅ Carrito visualizado correctamente - Página del carrito cargada");
                System.out.println("📄 URL actual: " + urlActual);
                
                // Mostrar información del carrito
                String textoCarrito = obtenerContadorCarrito();
                System.out.println("📊 Estado del carrito: " + textoCarrito);
                
                return true;
            } else {
                System.out.println("⚠️ No se pudo navegar a la página del carrito");
                return false;
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error al visualizar el carrito: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Obtiene la lista de productos destacados visibles
     */
    public int contarProductosDestacadosVisibles() {
        try {
            List<WebElement> productos = getElements(productosDestacados);
            System.out.println("📦 Productos destacados encontrados: " + productos.size());
            return productos.size();
        } catch (Exception e) {
            System.out.println("❌ Error al contar productos destacados: " + e.getMessage());
            return 0;
        }
    }
    
    /**
     * Procede al checkout haciendo clic en el botón "Checkout"
     */
    public boolean procederAlCheckout() {
        try {
            System.out.println("🛒 Haciendo clic en el botón 'Checkout'...");
            
            // Hacer clic en el botón de checkout
            waitForElementToBeVisible(botonCheckout);
            clickElement(botonCheckout);
            
            // Esperar a que cargue la página de checkout
            pause(3);
            
            // Verificar que estamos en la página de checkout
            String urlActual = getCurrentUrl();
            if (urlActual.contains("route=checkout/checkout")) {
                System.out.println("✅ Checkout iniciado correctamente - Página de checkout cargada");
                System.out.println("📄 URL actual: " + urlActual);
                return true;
            } else {
                System.out.println("⚠️ No se pudo navegar a la página de checkout");
                System.out.println("📄 URL actual: " + urlActual);
                return false;
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error al proceder al checkout: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Selecciona una opción de checkout (Guest Checkout, Register Account, etc.)
     */
    public boolean seleccionarOpcionCheckout(String opcion) {
        try {
            System.out.println("👤 Seleccionando opción de checkout: " + opcion);
            
            if (opcion.toLowerCase().contains("guest")) {
                // Hacer clic en el radio button Guest Checkout
                waitForElementToBeVisible(radioGuestCheckout);
                clickElement(radioGuestCheckout);
                
                // Verificar que el radio button esté seleccionado
                WebElement radioElement = waitForElementToBeVisible(radioGuestCheckout);
                boolean estaSeleccionado = radioElement.isSelected();
                
                if (estaSeleccionado) {
                    System.out.println("✅ Guest Checkout seleccionado correctamente");
                    return true;
                } else {
                    // Si el radio button no está seleccionado, intentar hacer clic en el label
                    System.out.println("⚠️ Intentando hacer clic en el label de Guest Checkout...");
                    clickElement(labelGuestCheckout);
                    pause(1);
                    
                    // Verificar nuevamente
                    radioElement = waitForElementToBeVisible(radioGuestCheckout);
                    estaSeleccionado = radioElement.isSelected();
                    
                    if (estaSeleccionado) {
                        System.out.println("✅ Guest Checkout seleccionado correctamente (via label)");
                        return true;
                    } else {
                        System.out.println("❌ No se pudo seleccionar Guest Checkout");
                        return false;
                    }
                }
            } else {
                System.out.println("❌ Opción de checkout no implementada: " + opcion);
                return false;
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error al seleccionar opción de checkout: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Obtiene la URL actual de la página
     */
    public String obtenerUrlActual() {
        return getCurrentUrl();
    }
    
    /**
     * Hace clic en un botón específico basado en su nombre
     * @param nombreBoton El nombre del botón a presionar
     * @return true si el botón fue presionado exitosamente, false en caso contrario
     */
    public boolean hacerClicEnBoton(String nombreBoton) {
        try {
            System.out.println("🔘 Buscando botón: " + nombreBoton);
            
            if ("Continue".equalsIgnoreCase(nombreBoton.trim())) {
                // Esperar a que el botón Continue esté disponible
                WebElement botonContinueElement = waitForElementToBeClickable(botonContinue);
                
                if (botonContinueElement != null) {
                    // Hacer scroll al botón si es necesario
                    scrollToElement(botonContinue);
                    
                    // Hacer clic en el botón
                    clickElement(botonContinue);
                    System.out.println("✅ Botón 'Continue' presionado correctamente");
                    return true;
                } else {
                    System.out.println("❌ No se encontró el botón 'Continue' o no es clickeable");
                    return false;
                }
            } else {
                System.out.println("❌ Botón no implementado: " + nombreBoton);
                return false;
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error al hacer clic en el botón '" + nombreBoton + "': " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Diligencia el formulario de información personal y de dirección en el checkout
     * @return true si el formulario fue diligenciado exitosamente, false en caso contrario
     */
    public boolean diligenciarFormularioCheckout() {
        try {
            System.out.println("📝 Iniciando diligenciamiento del formulario de checkout");
            
            // Datos de prueba para el formulario
            String firstName = "Juan";
            String lastName = "Pérez";
            String email = "juan.perez@test.com";
            String telephone = "3001234567";
            String company = "Empresa Test";
            String address1 = "Calle 123 #45-67";
            String address2 = "Apartamento 8B";
            String city = "Medellín";
            String postcode = "050001";
            
            // Diligenciar información personal
            System.out.println("👤 Diligenciando información personal...");
            
            // First Name
            WebElement firstNameField = waitForElementToBeClickable(inputFirstName);
            if (firstNameField != null) {
                firstNameField.clear();
                firstNameField.sendKeys(firstName);
                System.out.println("✅ Nombre: " + firstName);
            }
            
            // Last Name
            WebElement lastNameField = waitForElementToBeClickable(inputLastName);
            if (lastNameField != null) {
                lastNameField.clear();
                lastNameField.sendKeys(lastName);
                System.out.println("✅ Apellido: " + lastName);
            }
            
            // Email
            WebElement emailField = waitForElementToBeClickable(inputEmail);
            if (emailField != null) {
                emailField.clear();
                emailField.sendKeys(email);
                System.out.println("✅ Email: " + email);
            }
            
            // Telephone
            WebElement telephoneField = waitForElementToBeClickable(inputTelephone);
            if (telephoneField != null) {
                telephoneField.clear();
                telephoneField.sendKeys(telephone);
                System.out.println("✅ Teléfono: " + telephone);
            }
            
            // Diligenciar información de dirección
            System.out.println("🏠 Diligenciando información de dirección...");
            
            // Company (opcional)
            WebElement companyField = waitForElementToBeClickable(inputCompany);
            if (companyField != null) {
                companyField.clear();
                companyField.sendKeys(company);
                System.out.println("✅ Empresa: " + company);
            }
            
            // Address 1
            WebElement address1Field = waitForElementToBeClickable(inputAddress1);
            if (address1Field != null) {
                address1Field.clear();
                address1Field.sendKeys(address1);
                System.out.println("✅ Dirección 1: " + address1);
            }
            
            // Address 2 (opcional)
            WebElement address2Field = waitForElementToBeClickable(inputAddress2);
            if (address2Field != null) {
                address2Field.clear();
                address2Field.sendKeys(address2);
                System.out.println("✅ Dirección 2: " + address2);
            }
            
            // City
            WebElement cityField = waitForElementToBeClickable(inputCity);
            if (cityField != null) {
                cityField.clear();
                cityField.sendKeys(city);
                System.out.println("✅ Ciudad: " + city);
            }
            
            // Post Code
            WebElement postcodeField = waitForElementToBeClickable(inputPostcode);
            if (postcodeField != null) {
                postcodeField.clear();
                postcodeField.sendKeys(postcode);
                System.out.println("✅ Código postal: " + postcode);
            }
            
            // Country - Seleccionar Colombia si no está seleccionado
            WebElement countryDropdown = waitForElementToBeClickable(selectCountry);
            if (countryDropdown != null) {
                // Verificar si Colombia ya está seleccionado
                Select countrySelect = new Select(countryDropdown);
                String selectedCountry = countrySelect.getFirstSelectedOption().getText();
                
                if (!selectedCountry.contains("Colombia")) {
                    countrySelect.selectByValue("47"); // Colombia
                    System.out.println("✅ País seleccionado: Colombia");
                    
                    // Esperar 2 segundos para que cargue el dropdown de zona
                    pause(2);
                } else {
                    System.out.println("✅ País: Colombia (ya seleccionado)");
                }
            }
            
            // Zone/State - Seleccionar una región específica de Colombia
            WebElement zoneDropdown = waitForElementToBeClickable(selectZone);
            if (zoneDropdown != null) {
                // Esperar un poco más para asegurar que las opciones estén cargadas
                pause(1);
                
                Select zoneSelect = new Select(zoneDropdown);
                // Seleccionar Antioquia (o la primera opción disponible si no está Antioquia)
                try {
                    // Intentar seleccionar por texto que contenga "Antioquia"
                    java.util.List<WebElement> options = zoneSelect.getOptions();
                    boolean found = false;
                    
                    for (WebElement option : options) {
                        String optionText = option.getText();
                        if (optionText.contains("Antioquia") || optionText.contains("Medellin")) {
                            zoneSelect.selectByVisibleText(optionText);
                            System.out.println("✅ Región seleccionada: " + optionText);
                            found = true;
                            break;
                        }
                    }
                    
                    // Si no encontramos Antioquia, seleccionar la primera opción válida (no vacía)
                    if (!found && options.size() > 1) {
                        for (WebElement option : options) {
                            String optionText = option.getText().trim();
                            if (!optionText.isEmpty() && !optionText.contains("Please Select") && !optionText.equals("---")) {
                                zoneSelect.selectByVisibleText(optionText);
                                System.out.println("✅ Región seleccionada: " + optionText);
                                break;
                            }
                        }
                    }
                } catch (Exception e) {
                    System.out.println("⚠️ No se pudo seleccionar región específica, usando selección por defecto");
                }
            }
            
            // Verificar que el checkbox de dirección de envío esté marcado
            WebElement shippingCheckbox = waitForElementToBeClickable(checkboxShippingAddress);
            if (shippingCheckbox != null && !shippingCheckbox.isSelected()) {
                shippingCheckbox.click();
                System.out.println("✅ Checkbox de dirección de envío marcado");
            }
            
            System.out.println("📝 Formulario de checkout diligenciado exitosamente");
            return true;
            
        } catch (Exception e) {
            System.out.println("❌ Error al diligenciar el formulario de checkout: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Hace clic en el botón Continue del formulario de checkout (button-guest)
     * @return true si el botón fue presionado exitosamente, false en caso contrario
     */
    public boolean hacerClicEnBotonCheckoutContinue() {
        try {
            System.out.println("🔄 Buscando botón Continue del formulario de checkout (button-guest)");
            
            // Buscar y hacer clic en el botón Continue del formulario
            WebElement botonContinue = waitForElementToBeClickable(botonGuestContinue);
            if (botonContinue != null) {
                botonContinue.click();
                System.out.println("✅ Botón Continue del formulario presionado correctamente");
                
                // Esperar un momento para que se procese el formulario
                pause(3);
                
                return true;
            } else {
                System.out.println("❌ No se encontró el botón Continue del formulario");
                return false;
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error al hacer clic en el botón Continue del formulario: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Hace clic en el botón Continue de métodos de envío (button-shipping-method)
     * @return true si el botón fue presionado exitosamente, false en caso contrario
     */
    public boolean hacerClicEnBotonShippingMethodContinue() {
        try {
            System.out.println("🚚 Buscando botón Continue de métodos de envío (button-shipping-method)");
            
            // Buscar y hacer clic en el botón Continue de métodos de envío
            WebElement botonContinue = waitForElementToBeClickable(botonShippingMethodContinue);
            if (botonContinue != null) {
                botonContinue.click();
                System.out.println("✅ Botón Continue de métodos de envío presionado correctamente");
                
                // Esperar un momento para que se procese la selección de envío
                pause(3);
                
                return true;
            } else {
                System.out.println("❌ No se encontró el botón Continue de métodos de envío");
                return false;
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error al hacer clic en el botón Continue de métodos de envío: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Acepta los términos y condiciones marcando el checkbox
     * @return true si el checkbox fue marcado exitosamente, false en caso contrario
     */
    public boolean aceptarTerminosYCondiciones() {
        try {
            System.out.println("📋 Buscando checkbox de términos y condiciones (name='agree')");
            
            WebElement checkbox = waitForElementToBeClickable(checkboxTerminosCondiciones);
            
            if (checkbox != null && checkbox.isDisplayed()) {
                // Verificar si ya está marcado
                if (!checkbox.isSelected()) {
                    checkbox.click();
                    System.out.println("✅ Checkbox de términos y condiciones marcado correctamente");
                } else {
                    System.out.println("ℹ️ Checkbox de términos y condiciones ya estaba marcado");
                }
                
                // Pausa para permitir el procesamiento
                Thread.sleep(3000);
                
                return true;
            } else {
                System.out.println("❌ No se encontró el checkbox de términos y condiciones");
                return false;
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error al marcar el checkbox de términos y condiciones: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Hace clic en el botón Continue de métodos de pago (button-payment-method)
     * @return true si el botón fue presionado exitosamente, false en caso contrario
     */
    public boolean hacerClicEnBotonPaymentMethodContinue() {
        try {
            System.out.println("💳 Buscando botón Continue de métodos de pago (button-payment-method)");
            
            WebElement botonContinue = waitForElementToBeClickable(botonPaymentMethodContinue);
            
            if (botonContinue != null && botonContinue.isDisplayed()) {
                botonContinue.click();
                System.out.println("✅ Botón Continue de métodos de pago presionado correctamente");
                
                // Pausa para permitir el procesamiento
                Thread.sleep(3000);
                
                return true;
            } else {
                System.out.println("❌ No se encontró el botón Continue de métodos de pago");
                return false;
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error al hacer clic en el botón Continue de métodos de pago: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Confirma la orden haciendo clic en el botón "Confirm Order"
     * @return true si la orden fue confirmada exitosamente, false en caso contrario
     */
    public boolean confirmarOrden() {
        try {
            System.out.println("✅ Buscando botón Confirm Order (button-confirm)");
            
            WebElement botonConfirmar = waitForElementToBeClickable(botonConfirmarOrden);
            
            if (botonConfirmar != null && botonConfirmar.isDisplayed()) {
                botonConfirmar.click();
                System.out.println("✅ Botón Confirm Order presionado correctamente");
                
                // Pausa para permitir el procesamiento de la orden
                Thread.sleep(5000);
                
                return true;
            } else {
                System.out.println("❌ No se encontró el botón Confirm Order");
                return false;
            }
            
        } catch (Exception e) {
            System.out.println("❌ Error al confirmar la orden: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Verifica que aparezca el mensaje de éxito de la orden
     * @param mensajeEsperado El mensaje que se espera ver
     * @return true si el mensaje es visible, false en caso contrario
     */
    public boolean verificarMensajeExito(String mensajeEsperado) {
        try {
            System.out.println("🔍 Buscando mensaje de éxito: " + mensajeEsperado);
            
            // Dar tiempo extra para que cargue la página de éxito
            Thread.sleep(3000);
            
            // Imprimir información de la página actual
            String urlActual = driver.getCurrentUrl();
            String tituloActual = driver.getTitle();
            System.out.println("🌐 URL actual: " + urlActual);
            System.out.println("📄 Título actual: " + tituloActual);
            
            // Estrategia 1: Buscar el h1 específico con más tiempo
            try {
                System.out.println("🔍 Estrategia 1: Buscando h1 específico...");
                WebDriverWait waitLargo = new WebDriverWait(driver, Duration.ofSeconds(15));
                WebElement mensaje = waitLargo.until(ExpectedConditions.visibilityOfElementLocated(mensajeOrdenExitosa));
                
                if (mensaje != null && mensaje.isDisplayed()) {
                    String textoActual = mensaje.getText();
                    System.out.println("📝 Mensaje encontrado en h1: " + textoActual);
                    
                    if (textoActual.contains("order") && textoActual.contains("placed")) {
                        System.out.println("✅ Mensaje de éxito verificado correctamente");
                        return true;
                    }
                }
            } catch (Exception e) {
                System.out.println("⚠️ Estrategia 1 falló: " + e.getMessage());
            }
            
            // Estrategia 2: Buscar cualquier h1 que contenga palabras clave
            try {
                System.out.println("🔍 Estrategia 2: Buscando h1 con palabras clave...");
                By h1General = By.xpath("//h1[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'order') and contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'placed')]");
                WebElement mensajeGeneral = driver.findElement(h1General);
                if (mensajeGeneral != null && mensajeGeneral.isDisplayed()) {
                    String textoActual = mensajeGeneral.getText();
                    System.out.println("📝 Mensaje encontrado en h1 general: " + textoActual);
                    System.out.println("✅ Mensaje de éxito verificado con palabras clave");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("⚠️ Estrategia 2 falló: " + e.getMessage());
            }
            
            // Estrategia 3: Buscar cualquier elemento que contenga el texto
            try {
                System.out.println("🔍 Estrategia 3: Buscando cualquier elemento...");
                By cualquierElemento = By.xpath("//*[contains(text(), 'order') and contains(text(), 'placed')]");
                List<WebElement> elementos = driver.findElements(cualquierElemento);
                
                if (!elementos.isEmpty()) {
                    for (WebElement elem : elementos) {
                        if (elem.isDisplayed()) {
                            String texto = elem.getText();
                            System.out.println("📝 Elemento encontrado: " + elem.getTagName() + " - " + texto);
                            
                            if (texto.toLowerCase().contains("order") && texto.toLowerCase().contains("placed")) {
                                System.out.println("✅ Mensaje de éxito encontrado en elemento: " + elem.getTagName());
                                return true;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("⚠️ Estrategia 3 falló: " + e.getMessage());
            }
            
            // Estrategia 4: Verificar URL de éxito
            try {
                System.out.println("🔍 Estrategia 4: Verificando URL...");
                if (urlActual.contains("success") || urlActual.contains("checkout/success")) {
                    System.out.println("✅ La URL indica que la orden fue exitosa");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("⚠️ Estrategia 4 falló: " + e.getMessage());
            }
            
            // Estrategia 5: Buscar en el código fuente de la página
            try {
                System.out.println("🔍 Estrategia 5: Verificando código fuente...");
                String paginaCompleta = driver.getPageSource();
                if (paginaCompleta.contains("Your order has been placed") || 
                    paginaCompleta.contains("order has been successfully") ||
                    paginaCompleta.contains("order has been placed")) {
                    System.out.println("✅ Mensaje de éxito encontrado en el código fuente");
                    return true;
                }
            } catch (Exception e) {
                System.out.println("⚠️ Estrategia 5 falló: " + e.getMessage());
            }
            
            // Debug: Imprimir todos los h1 disponibles
            try {
                System.out.println("🔍 Debug: Buscando todos los h1 en la página...");
                List<WebElement> todosLosH1 = driver.findElements(By.tagName("h1"));
                System.out.println("📊 Se encontraron " + todosLosH1.size() + " elementos h1:");
                
                for (int i = 0; i < todosLosH1.size(); i++) {
                    WebElement h1 = todosLosH1.get(i);
                    if (h1.isDisplayed()) {
                        String texto = h1.getText();
                        System.out.println("   H1[" + i + "]: '" + texto + "'");
                    }
                }
            } catch (Exception e) {
                System.out.println("⚠️ Error al buscar h1s: " + e.getMessage());
            }
            
            System.out.println("❌ No se pudo verificar el mensaje de éxito con ninguna estrategia");
            return false;
            
        } catch (Exception e) {
            System.out.println("❌ Error general al verificar el mensaje de éxito: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
