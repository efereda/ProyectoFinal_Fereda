# 🚀 Trabajo Final Integrador - QA Automation E2E

Framework de pruebas automatizadas End-to-End (E2E) desarrollado para la validación del sistema **OrangeHRM Demo**, aplicando patrones de diseño avanzados y arquitecturas orientadas a comportamiento (BDD).

---

## 🛠️ Stack Tecnológico
* **Lenguaje:** Java (JDK 25)
* **Automatización Web:** Selenium WebDriver (v4.27.0)
* **Gestión de Navegadores:** WebDriverManager (v5.9.2)
* **Comportamiento (BDD):** Cucumber & Gherkin (v7.18.0)
* **Motor de Pruebas:** TestNG (v7.8.0)
* **Gestión de Dependencias:** Apache Maven
* **IDE:** IntelliJ IDEA

---

## 📁 Arquitectura del Proyecto (Page Object Model)
El proyecto implementa el patrón **POM (Page Object Model)** con herencia y encadenamiento de métodos (*Method Chaining*), estructurado de la siguiente manera:

```text
src/
├── main/
│   └── java/ar/org/icaro/pages/
│       ├── BasePage.java         # Métodos comunes (wait, click, type, isVisible)
│       ├── LoginPage.java        # Mapeo y acciones de autenticación
│       ├── DashboardPage.java    # Mapeo del panel principal y navegación
│       └── PIMPage.java          # Mapeo de búsqueda de empleados y tablas
└── test/
    ├── java/ar/org/icaro/
    │   ├── Runner/
    │   │   ├── Hooks.java        # Configuración @Before y @After (Lifecycle)
    │   │   └── TestRunner.java   # Configuración de Cucumber y TestNG
    │   └── Steps/
    │       └── FlujoPrincipalSteps.java # Step Definitions de Gherkin
    └── resources/
        └── features/
            └── flujo_completo.feature # Escenarios BDD en lenguaje natural
