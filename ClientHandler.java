// ===============================
// ClientHandler.java
// ===============================

import java.io.*;
import java.net.*;

public class ClientHandler extends Thread {

    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            while (true) {
                // ===============================
                // FORMATO:
                // TEXTO:hola
                // IMAGEN:ruta_imagen
                // ===============================

                String mensaje = entrada.readLine();

                if (mensaje == null) {
                    break;
                }

                System.out.println("MENSAJE CLIENTE: " + mensaje);

                // ===============================
                // DETECTAR TIPO
                // ===============================

                String tipo = detectarTipo(mensaje);

                String contenido = mensaje.substring(mensaje.indexOf(":") + 1);

                // ===============================
                // CREAR TAREA
                // ===============================

                Tarea tarea = new Tarea(tipo, contenido);

                // ===============================
                // AGREGAR A COLA
                // ===============================

                MainServidor.colaTrabajos.put(tarea);

                System.out.println("TAREA AGREGADA A COLA");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===============================
    // DETECTAR SI ES TEXTO O IMAGEN
    // ===============================

    private String detectarTipo(String mensaje) {
        if (mensaje.startsWith("TEXTO:")) {
            return "TEXTO";
        }

        if (mensaje.startsWith("IMAGEN:")) {
            return "IMAGEN";
        }

        return "DESCONOCIDO";
    }
}
