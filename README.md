# Proyecto SmartBooks - Sistema de Gestion de Libreria

## Presentacion
SmartBooks es una aplicacion movil desarrollada para la gestion integral de inventarios, ventas y usuarios de una libreria. El proyecto utiliza tecnologias modernas de desarrollo Android como Jetpack Compose para la interfaz de usuario y Ktor para el consumo de servicios web. La aplicacion permite el registro de clientes, gestion de stock de libros, control de lotes y visualizacion de estadisticas de ventas.

## Arquitectura y Tecnologias
- Lenguaje: Kotlin
- Interfaz: Jetpack Compose
- Cliente de Red: Ktor Client
- Gestion de Versiones: Gradle Version Catalog (libs.versions.toml)
- Version de Android Gradle Plugin (AGP): 9.0.0

## Requisitos del Sistema
- Android Studio Ladybug (2024.2.1) o superior.
- Java Development Kit (JDK) 17 o superior.
- Conexion a internet para la descarga de dependencias.

## Instrucciones de Ejecucion
1. Descargar el archivo del proyecto (ZIP) o clonar el repositorio.
2. Abrir Android Studio.
3. Seleccionar la opcion "Open" y buscar la carpeta raiz del proyecto: "APPSmartBooks_Integrado".
4. Esperar a que Gradle realice la sincronizacion inicial.
5. Seleccionar un dispositivo emulado o fisico con Android 8.0 (API 26) o superior.
6. Hacer clic en el boton "Run" (icono de play verde).

## Solucion de Problemas de Version (AGP)
En caso de que Android Studio muestre un error indicando "The project is using an incompatible version of Android Gradle Plugin", siga estos pasos:

1. Localice el archivo gradle/libs.versions.toml en el explorador de archivos del proyecto.
2. Busque la seccion [versions] al inicio del archivo.
3. Identifique la linea: agp = "9.0.0".
4. Si su version de Android Studio es mas antigua, cambie ese valor a "8.5.0" o a la version que su IDE le sugiera en el mensaje de error.
5. Haga clic en el boton "Sync Project with Gradle Files" que aparecera en la barra superior.

## Creditos
Desarrollado para la Corporacion Universitaria del Caribe (CECAR) como parte de las actividades del programa de Ingenieria.
