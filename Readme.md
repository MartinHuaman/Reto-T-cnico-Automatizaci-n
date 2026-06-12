# Reto Técnico de Automatización Web

## Descripción

Este proyecto contiene la automatización de pruebas funcionales para la página de Login de Automation Exercise utilizando Java, Selenium WebDriver, Cucumber y JUnit 5.

El objetivo es validar diferentes escenarios relacionados con la autenticación de usuarios mediante pruebas automatizadas bajo el enfoque BDD (Behavior Driven Development).

---

## Tecnologías Utilizadas

* Java 21
* Selenium WebDriver 4.34.0
* Cucumber 7.23.0
* JUnit 5
* Maven
* WebDriverManager 6.3.2
* IntelliJ IDEA

---

## Patrón de Diseño

El proyecto está estructurado utilizando el patrón Page Object Model (POM), permitiendo:

* Separación de responsabilidades.
* Mayor mantenibilidad.
* Reutilización de código.
* Fácil escalabilidad.

---

## Estructura del Proyecto

```text
src
├── test
│   ├── java
│   │   ├── hooks
│   │   │   └── Hooks.java
│   │   │
│   │   ├── locator
│   │   │   └── LoginLocator.java
│   │   │
│   │   ├── pages
│   │   │   ├── BasePage.java
│   │   │   └── LoginPage.java
│   │   │
│   │   ├── runner
│   │   │   └── TestRunner.java
│   │   │
│   │   └── stepdefinitions
│   │       └── LoginSteps.java
│   │
│   └── resources
│       └── features
│           └── Login.feature
│
└── pom.xml
```

---

## Escenarios Automatizados

### Login Exitoso

* Ingreso de correo válido.
* Ingreso de contraseña válida.
* Validación de autenticación correcta.

### Login Negativo

* Correo electrónico inválido.
* Validación del mensaje nativo del navegador.
* Credenciales incorrectas.

---

## Configuración del Proyecto

### Requisitos

* Java JDK 21
* Maven 3.9+
* Google Chrome
* IntelliJ IDEA (Opcional)

### Clonar el proyecto

```bash
git clone <url-del-repositorio>
```

### Descargar dependencias

```bash
mvn clean install
```

---

## Ejecución de Pruebas

### Ejecutar todos los escenarios

```bash
mvn test
```

### Ejecutar escenarios por Tag

Ejemplo:

```gherkin
@login
Scenario: Login exitoso
```

Configuración en el Runner:

```java
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = "@login"
)
```

Ejecutar:

```bash
mvn test
```

---

## Reportes

Al finalizar la ejecución se generan los siguientes reportes:

### HTML

```text
target/cucumber-report.html
```

### JSON

```text
target/cucumber.json
```

---

## Dependencias Principales

| Dependencia      | Versión |
| ---------------- | ------- |
| Selenium         | 4.34.0  |
| Cucumber         | 7.23.0  |
| JUnit            | 5.12.2  |
| WebDriverManager | 6.3.2   |
| Java             | 21      |

---

## Buenas Prácticas Implementadas

* Page Object Model (POM)
* Hooks para inicialización y cierre del navegador
* Localizadores centralizados
* Ejecución mediante Tags
* Assertions con JUnit 5
* Gestión automática de drivers mediante Selenium Manager

---

## Autor

Jorge Martin Huaman Quispe

QA Automation Engineer
