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

    public WorkerHandler(Socket socket, BufferedReader entrada) {
        this.socket = socket;

        // ===============================
        // GUARDAR READER EXISTENTE
        // ===============================

        this.entrada = entrada;

        try {
            salida = new PrintWriter(socket.getOutputStream(), true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        try {
            while (true) {
                String mensaje = entrada.readLine();

                if (mensaje == null) {
                    break;
                }

                System.out.println("MENSAJE WORKER: " + mensaje);

                if (mensaje.equalsIgnoreCase("LISTO")) {
                    libre = true;

                    System.out.println("WORKER DISPONIBLE");

                    MainServidor.workersEsperando.put(this);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void enviarTarea(Tarea tarea) {
        libre = false;

        String mensaje = tarea.getTipo() + ":" + tarea.getContenido();

        System.out.println("ENVIANDO A WORKER: " + mensaje);

        salida.println(mensaje);

        salida.flush();

        System.out.println("TAREA ENVIADA");
    }
}
