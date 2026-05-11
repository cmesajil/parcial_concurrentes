// MainServidor.java
// ===============================

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class MainServidor {

    // ===============================
    // LISTAS DE CLIENTES Y WORKERS
    // ===============================

    public static List<ClientHandler> clientes = Collections.synchronizedList(
        new ArrayList<>()
    );

    public static List<WorkerHandler> workers = Collections.synchronizedList(
        new ArrayList<>()
    );

    // ===============================
    // COLA DE TRABAJOS
    // ===============================

    public static BlockingQueue<Tarea> colaTrabajos =
        new LinkedBlockingQueue<>();

    // ===============================
    // COLA DE WORKERS ESPERANDO
    // ===============================

    public static BlockingQueue<WorkerHandler> workersEsperando =
        new LinkedBlockingQueue<>();

    public static void main(String[] args) {
        int puerto = 5000;

        try {
            ServerSocket servidor = new ServerSocket(puerto);

            System.out.println("SERVIDOR INICIADO EN PUERTO " + puerto);

            // ===============================
            // INICIAR SCHEDULER
            // ===============================

            Scheduler scheduler = new Scheduler();
            scheduler.start();

            // ===============================
            // THREAD PRINCIPAL
            // ACEPTA CONEXIONES
            // ===============================

            while (true) {
                Socket socket = servidor.accept();

                BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
                );

                // PRIMER MENSAJE DEFINE TIPO
                // CLIENTE o WORKER

                String tipoConexion = entrada.readLine();

                if (tipoConexion.equalsIgnoreCase("CLIENTE")) {
                    System.out.println("NUEVO CLIENTE");

                    ClientHandler cliente = new ClientHandler(socket);

                    clientes.add(cliente);

                    cliente.start();
                } else if (tipoConexion.equalsIgnoreCase("WORKER")) {
                    System.out.println("NUEVO WORKER");

                    WorkerHandler worker = new WorkerHandler(socket, entrada);

                    workers.add(worker);

                    worker.start();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
