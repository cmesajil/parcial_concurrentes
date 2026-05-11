public class Scheduler extends Thread {

    @Override
    public void run() {
        while (true) {
            try {
                System.out.println("\n[SCHEDULER] esperando tarea...");

                Tarea tarea = MainServidor.colaTrabajos.take();

                System.out.println("[SCHEDULER] tarea obtenida");

                System.out.println("[SCHEDULER] esperando worker...");

                WorkerHandler worker = MainServidor.workersEsperando.take();

                System.out.println("[SCHEDULER] worker encontrado");

                System.out.println("[SCHEDULER] enviando tarea...");

                worker.enviarTarea(tarea);

                System.out.println("[SCHEDULER] tarea enviada");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
