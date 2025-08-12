# language: es

Característica: Gestión del carrito de compras en OpenCart
  Como cliente de la tienda en línea
  Quiero poder agregar productos al carrito de compras
  Para poder realizar una compra posteriormente

  Antecedentes:
    Dado que estoy en la página principal de la tienda
    Y el carrito de compras está vacío

  Escenario: Agregar dos productos al carrito
    Cuando agrego "MacBook" al carrito
    Y agrego "iPhone" al carrito
    Y visualizo el carrito de compras
    Entonces el carrito debe mostrar 2 producto(s)
    Y el contador del carrito debe incrementar en 2
    Y debo ver que el carrito no está vacío
    Cuando procedo al checkout
    Entonces debo estar en la página de checkout
    Cuando selecciono "Guest Checkout"
    Y hago clic en el botón "Continue"
    Y diligencio el formulario de información personal y de dirección
    Y hago clic en el botón "Continue" del formulario de checkout
    Y hago clic en el botón "Continue" de métodos de envío
    Y acepto los términos y condiciones
    Y hago clic en el botón "Continue" de métodos de pago
    Y confirmo la orden
    Entonces debo ver el mensaje "Your order has been placed!"
