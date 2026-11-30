# Screenplay Demo RestAssured

<p align="center">
    <a href="https://www.credibanco.com/"> 
        <img src="https://www.credibanco.com/wp-content/uploads/2022/11/logo-web-principal-credibanco.png" title="Credibanco"> 
    </a>
</p>
Este proyecto es una demostración de automatización de pruebas de servicios REST utilizando el patrón Screenplay con Serenity BDD y RestAssured.

## Tecnologías y Frameworks Utilizados

- **Java**: Versión 21 o superior
- **Serenity BDD**: Framework para pruebas automatizadas basado en el patrón Screenplay
- **RestAssured**: Librería para pruebas de servicios REST en Java
- **Cucumber**: Para definición de escenarios en lenguaje Gherkin
- **JUnit**: Ejecución de pruebas
- **Maven/Gradle**: Gestión de dependencias y construcción del proyecto

<div align="left">
  <img src="https://s3.amazonaws.com/accredible_temp_credential_images/1573460724648430.png" height="40" alt="serenity logo"  />
  <img src="https://static1.smartbear.co/cucumber/media/images/logos/icons/cucumber-open-icon.svg" height="40" alt="cucumber logo"  />
  <img src="https://upload.wikimedia.org/wikipedia/zh/8/88/Java_logo.png" height="50" alt="java logo"  />
  <img src="https://miro.medium.com/v2/resize:fit:640/format:webp/1*kbSGIVukG6lL7JtAa9wiDA.png" height="50" alt="maven logo"  />
  <img src="https://upload.wikimedia.org/wikipedia/commons/9/9c/IntelliJ_IDEA_Icon.svg" height="50" alt="maven logo"  />
  <img src="https://upload.wikimedia.org/wikipedia/commons/3/3f/Git_icon.svg" height="50" alt="maven logo"  />
  <img src="https://1000logos.net/wp-content/uploads/2021/05/GitHub-logo.png" height="50" alt="maven logo"  />
</div>

## ¿Qué es el patrón Screenplay?

Screenplay es un patrón de diseño para automatización de pruebas que promueve la escritura de pruebas más legibles, mantenibles y reutilizables. En lugar de centrarse en scripts lineales, Screenplay modela las pruebas en términos de **actores** que realizan **tareas** y hacen **preguntas** sobre el sistema bajo prueba.

### Principales conceptos:
- **Actor**: Representa a un usuario o sistema que interactúa con la aplicación.
- **Tareas (Tasks)**: Acciones que un actor puede realizar (por ejemplo, realizar una petición POST).
- **Interacciones (Interactions)**: Acciones más pequeñas o atómicas.
- **Preguntas (Questions)**: Consultas que un actor puede hacer para verificar el estado del sistema.

## Estructura del Proyecto

```
src/
  main/
    java/
      interactions/   # Interacciones y servicios
      models/          # Modelos de datos
      questions/      # Preguntas para validaciones
      tasks/          # Tareas principales
      utils/          # Utilidades y helpers
  test/
    java/
      runners/        # Runners de pruebas
      stepsDefinition/# Definición de pasos de Cucumber
    resources/
      features/       # Archivos .feature de Cucumber
      serenity.conf   # Configuración de Serenity
```

## Instalación

1. Clona el repositorio:
   ```bash
   git clone <url-del-repositorio>
   ```
2. Ingresa al directorio del proyecto:
   ```bash
   cd screenplay_demo-restassured
   ```
3. Asegúrate de tener **Java 21** o superior instalado y configurado en tu sistema.
4. Instala las dependencias:
   - Con Maven:
     ```bash
     mvn clean install
     ```
   - Con Gradle:
     ```bash
     gradle clean build
     ```

## Ejecución

- Para ejecutar las pruebas automatizadas:
  - Con Maven:
    ```bash
    mvn verify
    ```
  - Con Gradle:
    ```bash
    gradle test
    ```

- Los reportes de Serenity se generan en:
  - Maven: `target/site/serenity/`
  - Gradle: `build/reports/serenity/`

## Recursos útiles
- [Documentación Serenity BDD](https://serenity-bdd.github.io/docs/tutorials/first_test)
- [Documentación RestAssured](https://rest-assured.io/)
- [Patrón Screenplay](https://serenity-bdd.github.io/docs/screenplay/screenplay_fundamentals)

---

**Autor:**
- Equipo de Automatización QA

