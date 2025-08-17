# 🧪 Proyecto de Automatización – Registro de Usuario

Este proyecto automatiza el flujo de registro de usuario utilizando **BDD con Cucumber**, **Selenium WebDriver** y **Java**. Se valida que el formulario funcione correctamente con múltiples combinaciones de datos válidos.

## 🛠️ Tecnologías utilizadas

- Java 17
- Maven
- Selenium WebDriver
- Cucumber + Gherkin
- IntelliJ IDEA
- HTML local (`registro.html`)

## 📂 Estructura del proyecto


src/ ├── main/ │   └── java/ │       └── pages/               # Page Object Model (si aplica) ├── test/ │   └── java/ │       ├── steps/               # Implementación de pasos │       ├── hooks/               # Setup y teardown del navegador │       └── runners/             # Configuración de ejecución │ └── resources/ └── features/                # Escenarios en Gherkin


## 🧪 Escenarios ejecutados

- ✅ Registro exitoso con datos válidos
- ✅ Registro con múltiples combinaciones de datos (Scenario Outline)
- ✅ Validación de mensaje de confirmación
- ✅ Uso de Tags: `@SmokeTest`, `@Registro`, `@Outline`


## 📊 Resultado

- Todos los escenarios pasaron correctamente (`exit code 0`)
- Reporte HTML generado en `/target`
- Proyecto listo para integración continua o despliegue en GitHub Actions

## 🚀 Cómo ejecutar

```bash
mvn test
