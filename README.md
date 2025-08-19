# Conversor de Monedas - Challenge Alura Latam

Este proyecto es una aplicación de consola (CLI) desarrollada en Java que funciona como un conversor de monedas. Permite a los usuarios obtener tasas de cambio actualizadas y realizar conversiones entre más de 160 divisas de todo el mundo, utilizando la [API de ExchangeRate-API](https://www.exchangerate-api.com/) para obtener datos en tiempo real.

![Conversor de Monedas](Conversor_Monedas.jpg)

## ✨ Características Principales

-   **Conversión de Moneda en Tiempo Real**: Convierte cualquier cantidad de una moneda de origen a una de destino utilizando las tasas de cambio más recientes.
-   **Listado de Monedas Soportadas**: Muestra una tabla completa y fácil de leer con todas las divisas disponibles, incluyendo su código, nombre y país/región.
-   **Interfaz de Consola Interactiva**: Un menú claro y sencillo (`convert`, `list`, `exit`) que guía al usuario para una experiencia fluida.
-   **Configuración Externa**: Gestiona la clave de la API a través de un archivo `app.properties`, manteniendo las credenciales separadas del código fuente.

## 🛠️ Tecnologías Utilizadas

-   **Lenguaje**: Java 17+
-   **Librerías**:
    -   **Gson**: Para la serialización y deserialización de datos JSON desde la API y archivos locales.
    -   **Java HTTP Client**: Para realizar las peticiones HTTP a la API de tasas de cambio.

## ⚙️ Configuración del Proyecto

Para poder ejecutar este proyecto en tu entorno local, sigue estos pasos:

### 1. Prerrequisitos

-   Tener instalado el **JDK (Java Development Kit)**, versión 17 o superior.
-   Un IDE como **IntelliJ IDEA** o Eclipse.

### 2. Configurar la API Key

La aplicación necesita una clave (API Key) para conectarse al servicio de tasas de cambio.

1.  Regístrate gratis en [ExchangeRate-API](https://www.exchangerate-api.com/) para obtener tu clave personal.
2.  Abre el archivo de configuración ubicado en: `Resources/app.properties`.
3.  Reemplaza el valor de `api.key` con tu clave personal:

    ```properties
    api.key=AQUI_VA_TU_API_KEY_PERSONAL
    api.url=[https://v6.exchangerate-api.com/v6/](https://v6.exchangerate-api.com/v6/)
    ```

### 3. Añadir la Librería Gson

Este proyecto depende de la librería Gson de Google. Si clonas el proyecto, necesitarás asegurarte de que tu IDE la reconozca. El proyecto ya incluye el archivo `.jar` en una carpeta `lib`.

Si usas **IntelliJ IDEA**:
1.  Ve a `File` > `Project Structure...`.
2.  Selecciona `Modules` y luego la pestaña `Dependencies`.
3.  Haz clic en el ícono `+` y elige `JARs or Directories...`.
4.  Navega hasta la carpeta `lib` dentro del proyecto y selecciona el archivo `gson-2.13.1.jar`.
5.  Asegúrate de que el "Scope" esté en `Compile` y haz clic en `OK`.

## 🚀 Cómo Ejecutar la Aplicación

La forma más sencilla de ejecutar el proyecto es directamente desde tu IDE:

1.  Abre el proyecto en IntelliJ IDEA.
2.  Navega hasta la clase principal en `src/com/finance/exchange/Application.java`.
3.  Haz clic en el ícono de "play" (▶️) que aparece a la izquierda del método `main`.
4.  Selecciona la opción **Run 'Application.main()'**.

La consola se abrirá y mostrará el menú principal de la aplicación.

## 📂 Estructura del Proyecto

El código está organizado siguiendo el Principio de Responsabilidad Única para facilitar su mantenimiento y escalabilidad:

/
├── lib/
│   └── gson-2.13.1.jar      # Librería de Gson
├── Resources/
│   ├── app.properties       # Archivo de configuración (API Key)
│   └── currency_data.json   # Listado local de monedas
└── src/
└── com/finance/exchange/
├── Application.java     # Punto de entrada de la aplicación
├── config/              # Clases para la gestión de configuración
├── model/               # Clases de datos (Records) para la API y monedas
├── service/             # Lógica de negocio (llamadas a la API, cálculos)
└── ui/                  # Lógica de la interfaz de usuario de consola

Instrucciones:

Copia todo el contenido del bloque de código de arriba.

Abre el archivo README.md que está en la raíz de tu proyecto. Si no existe, créalo.

Pega el contenido y guarda el archivo.

Tu repositorio ahora tendrá una presentación mucho más clara y profesional.