# 📱 Examen de Mobile Automation Project - SauceLabs Appium

## 📖 Descripción

Proyecto de automatización mobile desarrollado con:

* Java 11
* Appium
* Cucumber
* Serenity BDD
* Maven
* JUnit

El objetivo principal del proyecto es automatizar escenarios funcionales de la aplicación móvil SauceLabs Demo App, validando el comportamiento del carrito de compras y la correcta interacción de los productos dentro de la galería.

---

# 🚀 Tecnologías utilizadas

| Tecnología       | Uso                     |
| ---------------- | ----------------------- |
| Java 11          | Lenguaje principal      |
| Appium           | Automatización mobile   |
| Cucumber         | BDD                     |
| Serenity BDD     | Reportería y ejecución  |
| Maven            | Gestión de dependencias |
| JUnit            | Assertions y ejecución  |
| Android Studio   | SDK Android             |
| Appium Inspector | Inspección de locators  |

---

# 📂 Estructura del proyecto

```text
src
 └── test
      ├── java
      │    ├── com.bdd.glue
      │    ├── com.bdd.step
      │    ├── com.bdd.view
      │    ├── com.bdd.runner
      │    ├── com.mobile
      │    └── com.utils
      │
      └── resources
           └── features
```

---

# 🧩 Patrón implementado

El proyecto sigue una estructura basada en:

## ✅ Page Object Model (POM)

Separando responsabilidades en:

| Capa    | Responsabilidad                       |
| ------- | ------------------------------------- |
| View    | Manejo de elementos y acciones mobile |
| Step    | Lógica de negocio y validaciones      |
| Glue    | Mapeo de steps Cucumber               |
| Feature | Definición de escenarios BDD          |

---

# 🧪 Escenarios automatizados

## 🛒 Carrito de compras

Validaciones implementadas:

* Validación de carga de productos en galería
* Agregar productos al carrito
* Validación de contador del carrito
* Validación de cantidades agregadas
* Apertura del carrito de compras

---

# ✅ Casos de prueba automatizados

| Producto                | Cantidad |
| ----------------------- | -------- |
| Sauce Labs Backpack     | 1        |
| Sauce Labs Bolt T-Shirt | 1        |
| Sauce Labs Bike Light   | 2        |

---

# ⚙️ Configuración previa

## 📌 Requisitos

Tener instalado:

* Java 11
* Maven
* Android SDK
* Appium Server
* Node.js
* Android Studio
* Dispositivo Android o Emulador

---

# 🔧 Variables necesarias

Configurar variables de entorno:

```bash
ANDROID_HOME
JAVA_HOME
```

Agregar al PATH:

```bash
platform-tools
tools
tools/bin
```

---

# ▶️ Levantar Appium

Ejecutar:

```bash
appium
```

Servidor por defecto:

```text
http://127.0.0.1:4723
```

---

# ▶️ Ejecución del proyecto

## Ejecutar todos los escenarios

```bash
mvn clean verify
```

---

# 💻 Ejecutar desde IntelliJ

Ejecutar:

```text
RunnerTest.java
```

---

# 📊 Reportes

El proyecto genera:

* Reporte Serenity
* Reporte Cucumber
* Evidencias screenshot por step

---

# 📁 Ubicación de reportes

```text
target/site/serenity
```

```text
target/cucumber-reports
```

---

# 🛡️ Buenas prácticas implementadas

* Uso de waits explícitos
* Manejo de excepciones
* Captura de screenshots
* Logs detallados
* Assertions robustas
* Separación de responsabilidades
* Código reutilizable
* Compatibilidad con Java 11

---

# ⚠️ Consideraciones importantes

* Algunos productos de la aplicación SauceLabs Demo App pueden presentar comportamientos inestables o cierres inesperados de la aplicación.
* Se implementaron validaciones defensivas para detectar fallos reales de la app y evitar falsos positivos.
* El framework está preparado para detectar:

    * cierres inesperados
    * fallos de sesión Appium
    * inconsistencias del carrito
    * errores de sincronización UI

---

# 👨‍💻
