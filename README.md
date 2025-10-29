Cómo correr (JavaFX/Web/CLI), versión de Java y comando.
Descripción de endpoints usados.
Capturas de pantalla (GUI/Web) o ejemplos de salida (CLI).
Notas sobre rate limit y uso opcional de GITHUB_TOKEN .

Este proyecto es acerca de una api cliente de GitHub para consultar perfiles, repositorios y uso de rate limit. Incluye interfaz JavaFX y un modo CLI opcional para pruebas rápidas.
Requisitos:
Java 21 (LTS) recomendado, Maven 3.9+.
(Opcional) GITHUB_TOKEN para aumentar el límite de peticiones.
Al ser un proyecto de escritorio para correr el archivo, simplemente descarga el documento de github, abrelo con netbeans y correlo, no debería de suponer muchos. probloemas, solo contar con scene builder funcional.

NOTA: Este proyecto es de escritorio (JavaFX). Si quieres exponer endpoints HTTP para un “modo Web”, puedes añadir un módulo ligero (por ejemplo, SparkJava o Javalin) y publicar vistas; en este README ya están documentados los endpoints de GitHub que el cliente consume.

Versión de Java y comando.
Java: 21 (LTS).
Compilar: mvn clean package.
GUI: mvn javafx:run.
CLI: mvn -q exec:java -Dexec.mainClass=ui.MainApp -Dexec.args="usuario".

Descripción de endpoints usados:
El cliente consume la API pública de GitHub:
Perfil de usuario.
GET /users/{username}.
Datos usados: login, name, bio, location, blog, created_at, followers, following, avatar_url.
Repositorios del usuario.
GET /users/{username}/repos?per_page=100&sort=updated.
Datos usados por la tabla: name, description, language, stargazers_count, updated_at.
Lenguajes por repositorio (para porcentajes).
GET /repos/{owner}/{repo}/languages.
Suma de bytes por lenguaje → porcentajes (módulo domain.LanguageStats).
Rate limit actual.
GET /rate_limit.
Se muestra en la UI y/o CLI (limit, remaining, reset).
Base URL: https://api.github.com.
Si prefieres usar main en com.una.githubclient.App, cambia el -Dexec.mainClass= al nombre real de tu clase con public static void main.

NOTA: construcción / ejecución.
Si te aparece algo de JavaFX modules not found, asegúrate de usar Java 21 y que el pom.xml tenga el javafx-maven-plugin.
Para Windows con GPU antigua, puedes forzar renderizado software:
mvn javafx:run -Dprism.order=sw.


Evita subir target/ y .class al repo. Usa .gitignore:

target/
*.class
/.idea/
/.vscode/
nbproject/private/

Acontinuación las imagenes de la estructura de los paquetes y capturas de la interfaz esperada:

<img width="282" height="520" alt="Captura de pantalla 2025-10-29 164809" src="https://github.com/user-attachments/assets/57392c9d-dec0-4c45-b9c3-deead63c1d9b" />
<img width="591" height="419" alt="Captura de pantalla 2025-10-29 164843" src="https://github.com/user-attachments/assets/2beb6410-cb11-4616-b7ed-2c1e1b95463e" />



Imagenes de dos pruebas realizadas:
<img width="1361" height="762" alt="Captura de pantalla 2025-10-29 164910" src="https://github.com/user-attachments/assets/e69a671f-ffe0-4045-844b-8705d40e1c8d" />
<img width="1365" height="759" alt="Captura de pantalla 2025-10-29 164937" src="https://github.com/user-attachments/assets/0e2614ab-b51c-4c0c-a94c-632ebb1cafec" />





