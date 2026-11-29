pipeline {
    // Ejecuta en cualquier agente disponible (aquí, el propio contenedor Jenkins).
    agent any

    options {
        disableConcurrentBuilds()               // Evita dos despliegues simultáneos.
        timestamps()                            // Añade la hora a cada línea del log.
        timeout(time: 10, unit: 'MINUTES')      // Cancela la ejecución si se queda colgada.
        buildDiscarder(logRotator(numToKeepStr: '20')) // Conserva solo las últimas 20 ejecuciones.
    }

    stages {
        // BUILD: compila la aplicación y genera el artefacto (index.html).
        stage('Build') {
            steps {
                sh '''
                    rm -rf build
                    mkdir -p build/classes
                    javac -encoding UTF-8 -d build/classes src/App.java
                    java -cp build/classes App build/site/index.html
                '''
                // Guarda el HTML generado como artefacto descargable de la ejecución.
                archiveArtifacts artifacts: 'build/site/index.html', fingerprint: true
            }
        }

        // TEST: compila y ejecuta las pruebas unitarias.
        // Si alguna falla, el pipeline se detiene y Deploy NO se ejecuta.
        stage('Test') {
            steps {
                sh '''
                    javac -encoding UTF-8 -cp build/classes \
                      -d build/classes tests/AppTest.java
                    java -cp build/classes AppTest
                '''
            }
        }

        // DEPLOY: publica el HTML en el servidor Nginx de pruebas y lo verifica por HTTP.
        stage('Deploy') {
            steps {
                sh '''
                    destino=/var/jenkins_home/sitio-pruebas

                    # Copia a un archivo temporal y luego lo renombra (operación atómica):
                    # Nginx nunca sirve un archivo a medio escribir.
                    install -m 644 build/site/index.html "$destino/index.html.tmp"
                    mv "$destino/index.html.tmp" "$destino/index.html"

                    # Descarga la página desde Nginx y la compara con la que se construyó.
                    curl -fsS --retry 3 http://sitio-pruebas/ -o build/servido.html
                    cmp build/site/index.html build/servido.html
                    echo "Despliegue verificado: Nginx sirve el artefacto generado"
                '''
            }
        }
    }

    // POST: se ejecuta al final, haya éxito o fallo.
    post {
        always {
            emailext(
                to: env.DESTINATARIO,
                subject: "[CI/CD] ${env.JOB_NAME} #${env.BUILD_NUMBER}: ${currentBuild.currentResult}",
                body: """Resultado: ${currentBuild.currentResult}
Commit: ${env.GIT_COMMIT}
Ejecución: ${env.BUILD_URL}"""
            )
        }
    }
}