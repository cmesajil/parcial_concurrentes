import socket

from modulo_imagen import procesar_imagen
from modulo_texto import procesar_texto

HOST = "localhost"
PORT = 5000


# ===============================
# CONEXION
# ===============================

conexion = socket.socket(socket.AF_INET, socket.SOCK_STREAM)

conexion.connect((HOST, PORT))

print("WORKER CONECTADO")


# ===============================
# ARCHIVOS
# ===============================

entrada = conexion.makefile("r")
salida = conexion.makefile("w")


# ===============================
# IDENTIFICARSE
# ===============================

salida.write("WORKER\n")
salida.flush()

print("IDENTIFICADO COMO WORKER")


while True:
    print("\nENVIANDO LISTO")

    # ===============================
    # DECIR QUE ESTA LIBRE
    # ===============================

    salida.write("LISTO\n")
    salida.flush()

    print("ESPERANDO TAREA")

    # ===============================
    # ESPERAR TAREA
    # ===============================

    tarea = entrada.readline().strip()

    if not tarea:
        break

    print(f"\nTAREA RECIBIDA: {tarea}")

    tipo, contenido = tarea.split(":", 1)

    # ===============================
    # TEXTO
    # ===============================

    if tipo == "TEXTO":
        resultado = procesar_texto(contenido)

        print(f"\nRESULTADO: {resultado}")

    # ===============================
    # IMAGEN
    # ===============================

    elif tipo == "IMAGEN":
        resultado = procesar_imagen(contenido)

        print(f"\nRESULTADO: {resultado}")

    else:
        print("TIPO DESCONOCIDO")
