// ===============================
// WorkerHandler.java
// ===============================

import java.io.*;
import java.net.*;

public class WorkerHandler extends Thread {

    private Socket socket;

    private PrintWriter salida;
    private BufferedReader entrada;

    private boolean libre = true;

    public WorkerHandler(Socket socket) {
        this.socket = socket;

        try {
            salida = new PrintWriter(socket.getOutputStream(), true);

            entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        try {
            while (true) {
                // ===============================
                // WORKER PIDE TRABAJO
                // ===============================

                String mensaje = entrada.readLine();

                if (mensaje == null) {
                    break;
                }

                if (mensaje.equalsIgnoreCase("LISTO")) {
                    libre = true;

                    System.out.println("WORKER DISPONIBLE");

                    // ===============================
                    // AGREGAR A COLA DE ESPERA
                    // ===============================

                    MainServidor.workersEsperando.put(this);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===============================
    // ENVIAR TAREA AL WORKER
    // ===============================

    public void enviarTarea(Tarea tarea) {
        libre = false;

        salida.println(tarea.getTipo() + ":" + tarea.getContenido());

        System.out.println("TAREA ENVIADA AL WORKER");
    }

    public boolean estaLibre() {
        return libre;
    }
}
