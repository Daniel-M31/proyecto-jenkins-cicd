# Proyecto CI/CD con Jenkins, GitHub y Docker

Proyecto del primer parcial de Gestión de la Configuración del Software.

## Objetivo
Automatizar la construcción, las pruebas y el despliegue de una aplicación Java
mediante un pipeline de Jenkins que se activa con cada `git push` a la rama `main`.

## Flujo
GitHub (push) → webhook → Jenkins → Build → Test → Deploy → Nginx (http://localhost:8081)
Al finalizar, Jenkins envía un correo con el resultado.

## Estructura
```
src/App.java          Genera la página HTML
tests/AppTest.java    Pruebas unitarias (6 casos)
Jenkinsfile           Definición del pipeline (Build, Test, Deploy, notificación)
```

## Ejecutar manualmente (requiere JDK 15 o superior)
```bash
mkdir -p build/classes
javac -encoding UTF-8 -d build/classes src/App.java
javac -encoding UTF-8 -cp build/classes -d build/classes tests/AppTest.java
java -cp build/classes AppTest
java -cp build/classes App build/site/index.html
```

## Repositorio
https://github.com/DoggerThe/proyecto-jenkins-cicd