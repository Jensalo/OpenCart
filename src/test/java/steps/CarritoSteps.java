package steps;

import hooks.Hooks;
import io.cucumber.java.es.*;
import org.junit.jupiter.api.Assertions;
import pages.HomePage;

/**
 * Definiciones de pasos (Step Definitions) para los escenarios del carrito de compras
 * Mapea los pasos escritos en Gherkin a métodos Java
 */
public class CarritoSteps {
    
    private HomePage homePage;
    private int cantidadInicialCarrito;
    private int cantidadFinalCarrito;
    
    @Dado("que estoy en la página principal de la tienda")
    public void queEstoyEnLaPaginaPrincipalDeLaTienda() {
        homePage = new HomePage(Hooks.getDriver());
        
        // Verificar que la página principal esté cargada
        boolean paginaCargada = homePage.esPaginaDeInicioVisible();
        Assertions.assertTrue(paginaCargada, 
            "❌ La página principal de la tienda no se cargó correctamente");
        
        System.out.println("✅ Usuario está en la página principal de la tienda");
    }
    
    @Y("el carrito de compras está vacío")
    public void elCarritoDeComprasEstaVacio() {
        // Obtener cantidad inicial del carrito
        cantidadInicialCarrito = homePage.obtenerCantidadProductosEnCarrito();
        
        // Verificar que el contador muestre 0 items
        boolean carritoVacio = cantidadInicialCarrito == 0;
        Assertions.assertTrue(carritoVacio, 
            "❌ El carrito no está vacío. Cantidad actual: " + cantidadInicialCarrito);
        
        System.out.println("✅ Carrito de compras confirmado como vacío");
    }
    
    @Cuando("agrego {string} al carrito")
    public void agregoAlCarrito(String nombreProducto) {
        System.out.println("🛒 Agregando producto al carrito: " + nombreProducto);
        
        // Verificar que el producto esté visible antes de agregarlo
        boolean productoVisible = homePage.esProductoVisible(nombreProducto);
        Assertions.assertTrue(productoVisible, 
            "❌ El producto '" + nombreProducto + "' no está visible en la página");
        
        // Agregar el producto específico al carrito
        switch (nombreProducto.toLowerCase()) {
            case "macbook":
                homePage.agregarMacBookAlCarrito();
                break;
            case "iphone":
                homePage.agregarIPhoneAlCarrito();
                break;
            case "apple cinema 30":
            case "apple cinema":
                homePage.agregarAppleCinemaAlCarrito();
                break;
            case "canon eos 5d":
            case "canon eos":
                homePage.agregarCanonEOSAlCarrito();
                break;
            default:
                Assertions.fail("❌ Producto no reconocido: " + nombreProducto);
                break;
        }
        
        System.out.println("✅ Producto '" + nombreProducto + "' agregado al carrito");
    }
    
    @Entonces("el carrito debe mostrar {int} producto\\(s)")
    public void elCarritoDebeMostrarProductos(int cantidadEsperada) {
        // Obtener la cantidad actual del carrito
        cantidadFinalCarrito = homePage.obtenerCantidadProductosEnCarrito();
        
        // Verificar que la cantidad sea la esperada
        boolean cantidadCorrecta = homePage.verificarCantidadEnCarrito(cantidadEsperada);
        Assertions.assertTrue(cantidadCorrecta, 
            String.format("❌ Cantidad incorrecta en carrito. Esperada: %d, Actual: %d", 
                         cantidadEsperada, cantidadFinalCarrito));
        
        System.out.println("✅ Carrito muestra correctamente " + cantidadEsperada + " producto(s)");
    }
    
    @Y("el contador del carrito debe incrementar en {int}")
    public void elContadorDelCarritoDebeIncrementarEn(int incrementoEsperado) {
        int incrementoReal = cantidadFinalCarrito - cantidadInicialCarrito;
        
        Assertions.assertEquals(incrementoEsperado, incrementoReal,
            String.format("❌ El incremento del carrito no es correcto. Esperado: %d, Real: %d", 
                         incrementoEsperado, incrementoReal));
        
        System.out.println("✅ Contador del carrito incrementó correctamente en " + incrementoEsperado);
    }
    
    @Cuando("agrego los siguientes productos al carrito:")
    public void agregoLosSiguientesProductosAlCarrito(io.cucumber.datatable.DataTable dataTable) {
        // Obtener la lista de productos de la tabla de datos
        java.util.List<String> productos = dataTable.asList();
        
        System.out.println("🛒 Agregando múltiples productos al carrito:");
        
        for (String producto : productos) {
            System.out.println("  - " + producto);
            agregoAlCarrito(producto);
            
            // Pequeña pausa entre productos para evitar problemas de sincronización
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        System.out.println("✅ Todos los productos han sido agregados al carrito");
    }
    
    @Entonces("debo ver que el carrito no está vacío")
    public void deboVerQueElCarritoNoEstaVacio() {
        int cantidadActual = homePage.obtenerCantidadProductosEnCarrito();
        
        Assertions.assertTrue(cantidadActual > 0, 
            "❌ El carrito sigue vacío después de agregar productos");
        
        System.out.println("✅ Carrito confirmado como no vacío. Cantidad: " + cantidadActual);
    }
    
    @Y("el texto del carrito debe cambiar de {string} a algo diferente")
    public void elTextoDelCarritoDebeCambiarDeASo(String textoInicial) {
        String textoActual = homePage.obtenerContadorCarrito();
        
        Assertions.assertNotEquals(textoInicial, textoActual,
            "❌ El texto del carrito no cambió después de agregar productos");
        
        System.out.println("✅ Texto del carrito cambió correctamente:");
        System.out.println("  Inicial: " + textoInicial);
        System.out.println("  Actual: " + textoActual);
    }
    
    @Entonces("debo ver que los siguientes productos están disponibles:")
    public void deboVerQueLosSiguientesProductosEstanDisponibles(io.cucumber.datatable.DataTable dataTable) {
        // Obtener la lista de productos de la tabla de datos
        java.util.List<String> productos = dataTable.asList();
        
        System.out.println("🔍 Verificando disponibilidad de productos:");
        
        for (String producto : productos) {
            boolean productoVisible = homePage.esProductoVisible(producto);
            Assertions.assertTrue(productoVisible, 
                "❌ El producto '" + producto + "' no está visible en la página");
            System.out.println("  ✅ " + producto + " - Disponible");
        }
        
        System.out.println("✅ Todos los productos están disponibles en la página principal");
    }
    
    @Y("visualizo el carrito de compras")
    public void visualizoElCarritoDeCompras() {
        System.out.println("👀 Visualizando el carrito de compras...");
        
        // Hacer clic en el botón del carrito para visualizar su contenido
        boolean carritoVisualizado = homePage.visualizarCarrito();
        
        Assertions.assertTrue(carritoVisualizado, 
            "❌ No se pudo visualizar el carrito de compras");
        
        System.out.println("✅ Carrito de compras visualizado correctamente");
        
        // Pequeña pausa para que el usuario pueda ver el carrito
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @Y("procedo al checkout")
    public void procedoAlCheckout() {
        System.out.println("🛒 Procediendo al checkout...");
        
        // Hacer clic en el botón de checkout
        boolean checkoutIniciado = homePage.procederAlCheckout();
        
        Assertions.assertTrue(checkoutIniciado, 
            "❌ No se pudo proceder al checkout");
        
        System.out.println("✅ Checkout iniciado correctamente");
        
        // Pequeña pausa para que cargue la página de checkout
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @Entonces("debo estar en la página de checkout")
    public void deboEstarEnLaPaginaDeCheckout() {
        System.out.println("🔍 Verificando que estamos en la página de checkout...");
        
        // Verificar que estamos en la URL de checkout
        String urlActual = homePage.obtenerUrlActual();
        boolean esPaginaCheckout = urlActual.contains("route=checkout/checkout");
        
        Assertions.assertTrue(esPaginaCheckout, 
            "❌ No estamos en la página de checkout. URL actual: " + urlActual);
        
        System.out.println("✅ Confirmado: estamos en la página de checkout");
        System.out.println("📄 URL actual: " + urlActual);
    }
    
    @Cuando("selecciono {string}")
    public void selecciono(String opcionCheckout) {
        System.out.println("👤 Seleccionando opción de checkout: " + opcionCheckout);
        
        // Seleccionar la opción de checkout
        boolean opcionSeleccionada = homePage.seleccionarOpcionCheckout(opcionCheckout);
        
        Assertions.assertTrue(opcionSeleccionada, 
            "❌ No se pudo seleccionar la opción: " + opcionCheckout);
        
        System.out.println("✅ Opción seleccionada correctamente: " + opcionCheckout);
        
        // Pequeña pausa para que se procese la selección
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @Y("hago clic en el botón {string}")
    public void hagoClicEnElBoton(String nombreBoton) {
        System.out.println("🔘 Haciendo clic en el botón: " + nombreBoton);
        
        // Hacer clic en el botón especificado
        boolean botonClicado = homePage.hacerClicEnBoton(nombreBoton);
        
        Assertions.assertTrue(botonClicado, 
            "❌ No se pudo hacer clic en el botón: " + nombreBoton);
        
        System.out.println("✅ Botón '" + nombreBoton + "' presionado correctamente");
        
        // Pequeña pausa para que se procese la acción
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @Y("diligencio el formulario de información personal y de dirección")
    public void diligencioElFormularioDeInformacionPersonalYDeDireccion() {
        System.out.println("📝 Diligenciando formulario de información personal y de dirección");
        
        // Diligenciar el formulario con datos de prueba
        boolean formularioDiligenciado = homePage.diligenciarFormularioCheckout();
        
        Assertions.assertTrue(formularioDiligenciado, 
            "❌ No se pudo diligenciar el formulario de información personal y de dirección");
        
        System.out.println("✅ Formulario de información personal y de dirección diligenciado correctamente");
        
        // Pequeña pausa para que se procese la información
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @Y("hago clic en el botón \"Continue\" del formulario de checkout")
    public void hagoClicEnElBotonContinueDelFormularioDeCheckout() {
        System.out.println("🔄 Haciendo clic en el botón Continue del formulario de checkout");
        
        boolean resultado = homePage.hacerClicEnBotonCheckoutContinue();
        
        if (resultado) {
            System.out.println("✅ Botón Continue del formulario presionado correctamente");
        } else {
            System.out.println("❌ Error al hacer clic en el botón Continue del formulario");
            throw new RuntimeException("No se pudo hacer clic en el botón Continue del formulario de checkout");
        }
    }
    
    @Y("hago clic en el botón \"Continue\" de métodos de envío")
    public void hagoClicEnElBotonContinueDeMetodosDeEnvio() {
        System.out.println("🚚 Haciendo clic en el botón Continue de métodos de envío");
        
        boolean resultado = homePage.hacerClicEnBotonShippingMethodContinue();
        
        if (resultado) {
            System.out.println("✅ Botón Continue de métodos de envío presionado correctamente");
        } else {
            System.out.println("❌ Error al hacer clic en el botón Continue de métodos de envío");
            throw new RuntimeException("No se pudo hacer clic en el botón Continue de métodos de envío");
        }
    }
    
    @Y("acepto los términos y condiciones")
    public void aceptoLosTerminosYCondiciones() {
        System.out.println("📋 Aceptando los términos y condiciones");
        
        boolean resultado = homePage.aceptarTerminosYCondiciones();
        
        if (resultado) {
            System.out.println("✅ Términos y condiciones aceptados correctamente");
        } else {
            System.out.println("❌ Error al aceptar los términos y condiciones");
            throw new RuntimeException("No se pudo aceptar los términos y condiciones");
        }
    }
    
    @Y("hago clic en el botón \"Continue\" de métodos de pago")
    public void hagoClicEnElBotonContinueDeMetodosDePago() {
        System.out.println("💳 Haciendo clic en el botón Continue de métodos de pago");
        
        boolean resultado = homePage.hacerClicEnBotonPaymentMethodContinue();
        
        if (resultado) {
            System.out.println("✅ Botón Continue de métodos de pago presionado correctamente");
        } else {
            System.out.println("❌ Error al hacer clic en el botón Continue de métodos de pago");
            throw new RuntimeException("No se pudo hacer clic en el botón Continue de métodos de pago");
        }
    }
    
    @Y("confirmo la orden")
    public void confirmoLaOrden() {
        System.out.println("✅ Confirmando la orden de compra");
        
        boolean resultado = homePage.confirmarOrden();
        
        if (resultado) {
            System.out.println("✅ Orden confirmada correctamente");
        } else {
            System.out.println("❌ Error al confirmar la orden");
            throw new RuntimeException("No se pudo confirmar la orden de compra");
        }
    }
    
    @Entonces("debo ver el mensaje {string}")
    public void deboVerElMensaje(String mensajeEsperado) {
        System.out.println("🔍 Verificando mensaje: " + mensajeEsperado);
        
        boolean mensajeVisible = homePage.verificarMensajeExito(mensajeEsperado);
        
        if (mensajeVisible) {
            System.out.println("✅ Mensaje verificado correctamente: " + mensajeEsperado);
        } else {
            System.out.println("❌ No se encontró el mensaje esperado: " + mensajeEsperado);
            throw new RuntimeException("No se encontró el mensaje de éxito esperado");
        }
    }
}
