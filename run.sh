#!/bin/bash

# 1. Crear la carpeta target si no existe
if [ ! -d "target" ]; then
  mkdir target
fi

# 2. Compilar todos los archivos .java enviándolos a target
echo "Compilando..."
javac -d target *.java

# 3. Verificar si la compilación fue exitosa
if [ $? -eq 0 ]; then
    echo "Compilación exitosa. Iniciando Servidor..."
    # 4. Entrar a target y ejecutar
    cd target && java MainServidor
else
    echo "Error en la compilación. Revisa tu código."
    exit 1
fi
