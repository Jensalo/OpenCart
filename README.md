# 🛒 Automatización OpenCart - Ejercicio Sofka

## 📋 Descripción del Proyecto

Este proyecto implementa la automatización del flujo completo de compras en OpenCart utilizando Selenium WebDriver con Java, siguiendo las mejores prácticas de automatización con el patrón Page Object Model (POM), Cucumber con Gherkin en español, y Serenity BDD para reportes avanzados.

## 🏗️ Arquitectura del Proyecto

```
src/
├── test/
│   └── java/
│       ├── features/
│       │   └── carrito.feature           # Escenarios en Gherkin (Español)
│       ├── pages/
│       │   └── HomePage.java             # Page Object Model
│       ├── runners/
│       │   └── TestRunnerIT.java         # Ejecutor de pruebas Cucumber
│       ├── steps/
│       │   └── CarritoSteps.java         # Definiciones de pasos
│       └── utils/
│           └── BasePage.java             # Utilidades base
```

## 🛠️ Tecnologías Utilizadas

- **Java 11** - Lenguaje de programación
- **Selenium WebDriver 4.15.0** - Automatización web
- **Cucumber 7.14.0** - Framework BDD con Gherkin en español
- **JUnit 4/5** - Framework de pruebas
- **Serenity BDD 4.0.26** - Reportes avanzados y living documentation
- **WebDriverManager 5.5.3** - Gestión automática de drivers
- **Maven 3.9.11** - Gestión de dependencias y build
- **Chrome WebDriver** - Navegador para automatización

## 📦 Prerrequisitos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

1. **Java 11 o superior**
   ```bash
   java -version
   ```

2. **Maven 3.6 o superior**
   ```bash
   mvn -version
   ```

3. **Google Chrome** (última versión)

4. **Git** (para clonar el repositorio)

## ⚙️ Configuración del Proyecto

### 1. Clonar el Repositorio
```bash
git clone <url-del-repositorio>
cd Ejercicio1_Sofka
```

### 2. Instalar Dependencias
```bash
mvn clean compile
```

### 3. Compilar Clases de Prueba
```bash
mvn test-compile
```

## 🚀 Ejecución de Pruebas

### Comando Principal (Recomendado)
```bash
mvn clean verify
```
Este comando ejecuta el ciclo completo: limpieza, compilación, pruebas unitarias, pruebas de integración y generación de reportes.

### Comandos Alternativos

#### Ejecutar solo pruebas de integración:
```bash
mvn failsafe:integration-test
```

#### Ejecutar con limpieza previa:
```bash
mvn clean failsafe:integration-test
```

#### Ver reportes generados:
```bash
mvn serenity:aggregate
```

### ⚠️ Comando NO Funcional
```bash
mvn clean test  # ❌ NO ejecuta las pruebas
```
**Razón:** Las pruebas están configuradas como pruebas de integración (IT) no como pruebas unitarias.

## 📊 Visualización de Resultados

### 1. Consola
Los resultados se muestran en tiempo real en la consola con:
- ✅ Pasos exitosos en verde
- ❌ Pasos fallidos en rojo
- 📋 Log detallado de cada acción
- 🔍 Debug información para troubleshooting

### 2. Reportes Serenity BDD
Después de la ejecución, se generan reportes HTML en:
```
target/site/serenity/index.html
```

### 3. Capturas de Pantalla
Las capturas automáticas se guardan en:
```
target/site/serenity/screenshots/
```

## 🎯 Escenario de Prueba

### Flujo Completo Automatizado:

**Escenario:** Agregar dos productos al carrito
1. ✅ Navegar a la página principal de OpenCart
2. ✅ Verificar que el carrito está vacío
3. ✅ Agregar "MacBook" al carrito
4. ✅ Agregar "iPhone" al carrito
5. ✅ Visualizar el carrito de compras
6. ✅ Verificar que el carrito muestra 2 productos
7. ✅ Verificar incremento del contador del carrito
8. ✅ Confirmar que el carrito no está vacío
9. ✅ Proceder al checkout
10. ✅ Verificar llegada a página de checkout
11. ✅ Seleccionar "Guest Checkout"
12. ✅ Hacer clic en primer botón "Continue"
13. ✅ Diligenciar formulario completo (datos personales + dirección)
14. ✅ Hacer clic en segundo botón "Continue" (formulario)
15. ✅ Hacer clic en tercer botón "Continue" (métodos de envío)
16. ✅ Aceptar términos y condiciones
17. ✅ Hacer clic en cuarto botón "Continue" (métodos de pago)
18. ✅ Confirmar la orden (botón "Confirm Order")
19. ⚠️ Verificar mensaje "Your order has been placed!" (en debugging)

## 🔧 Troubleshooting

### Problemas Comunes y Soluciones

#### 1. Error "Tests run: 0"
**Causa:** Usar `mvn test` en lugar de comandos de integración
**Solución:** Usar `mvn failsafe:integration-test` o `mvn clean verify`

#### 2. Chrome no se abre
**Causa:** Problemas con WebDriverManager o versión de Chrome
**Solución:** 
- Actualizar Chrome a la última versión
- Verificar conexión a internet (WebDriverManager descarga drivers automáticamente)

#### 3. SSL Certificate errors
**Causa:** Certificados HTTPS del sitio de prueba
**Solución:** Ya configurado en el proyecto con argumentos de Chrome:
```java
--ignore-certificate-errors
--allow-running-insecure-content
--disable-web-security
```

#### 4. Timeouts en elementos
**Causa:** Elementos tardan en cargar
**Solución:** El proyecto incluye esperas inteligentes configuradas en `BasePage.java`

## 📝 Estructura de Datos de Prueba

### Productos de Prueba:
- **MacBook** - Laptop de prueba
- **iPhone** - Smartphone de prueba

### Datos de Formulario:
- **Nombre:** Juan
- **Apellido:** Pérez  
- **Email:** juan.perez@test.com
- **Teléfono:** 3001234567
- **Empresa:** Empresa Test
- **Dirección 1:** Calle 123 #45-67
- **Dirección 2:** Apartamento 8B
- **Ciudad:** Medellín
- **Código Postal:** 050001
- **País:** Colombia
- **Región:** Antioquia

## 🌐 URL de Prueba

**Sitio Web:** http://opencart.abstracta.us/

## 📄 Archivos Importantes

### 1. `carrito.feature`
Contiene el escenario BDD en español con 19 pasos completos del flujo de compra.

### 2. `HomePage.java`
Page Object Model con más de 40 localizadores y métodos para toda la interacción web.

### 3. `CarritoSteps.java`
Implementación de todos los pasos de Gherkin con manejo robusto de errores.

### 4. `TestRunnerIT.java`
Configuración de Cucumber con Serenity BDD para ejecución de pruebas.

## ✨ Características Avanzadas

- **🔄 Manejo Inteligente de Dropdowns:** Automáticamente selecciona país y luego región
- **⏱️ Esperas Dinámicas:** WebDriverWait configurado para elementos críticos
- **📸 Capturas Automáticas:** Screenshots en cada fallo para debugging
- **🔍 Debug Extensivo:** Logs detallados para troubleshooting
- **🛡️ Manejo de Errores:** Try-catch comprehensivo con mensajes descriptivos
- **🌍 Bypass SSL:** Configuración automática para certificados de desarrollo
- **📊 Reportes HTML:** Living documentation con Serenity BDD

## 👥 Contribución

Para contribuir al proyecto:

1. Fork el repositorio
2. Crear una rama feature (`git checkout -b feature/nueva-funcionalidad`)
3. Commit los cambios (`git commit -am 'Agregar nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Crear un Pull Request

## 📞 Soporte

Para dudas o problemas:
- Revisar la sección de Troubleshooting
- Verificar logs en consola
- Consultar reportes Serenity BDD
- Revisar capturas de pantalla automáticas

---

**✅ Estado del Proyecto:** 18 de 19 pasos funcionando correctamente (94% completitud)
**🎯 Objetivo:** Automatización completa del flujo de compras E2E en OpenCart
