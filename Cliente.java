// ===============================
// Cliente.java
// ===============================

import java.io.*;
import java.net.*;
// NUEVOS IMPORTS
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {
        String host = "localhost";
        int puerto = 5000;

        try {
            // ===============================
            // CONECTAR AL SERVIDOR
            // ===============================

            Socket socket = new Socket(host, puerto);

            System.out.println("CONECTADO AL SERVIDOR");

            // ===============================
            // FLUJOS
            // ===============================

            PrintWriter salida = new PrintWriter(
                socket.getOutputStream(),
                true
            );

            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            Scanner scanner = new Scanner(System.in);

            // ===============================
            // IDENTIFICARSE COMO CLIENTE
            // ===============================

            salida.println("CLIENTE");

            // ===============================
            // MENU PRINCIPAL
            // ===============================

            while (true) {
                System.out.println("\n===== MENU =====");

                System.out.println("1. Enviar texto");
                System.out.println("2. Enviar imagen");
                System.out.println("3. Salir");

                System.out.print("OPCION: ");

                String opcion = scanner.nextLine();

                // ===============================
                // ENVIAR TEXTO
                // ===============================

                if (opcion.equals("1")) {
                    System.out.print("INGRESE TEXTO: ");

                    String texto = scanner.nextLine();

                    salida.println("TEXTO:" + texto);

                    System.out.println("TEXTO ENVIADO");
                }
                // ===============================
                // ENVIAR IMAGEN
                // ===============================
                else if (opcion.equals("2")) {
                    System.out.print("RUTA IMAGEN: ");

                    String ruta = scanner.nextLine();

                    // ===============================
                    // LEER IMAGEN
                    // ===============================

                    Path path = Paths.get(ruta);

                    byte[] bytes = Files.readAllBytes(path);

                    // ===============================
                    // CONVERTIR A BASE64
                    // ===============================

                    String base64 = Base64.getEncoder().encodeToString(bytes);

                    // ===============================
                    // ENVIAR
                    // ===============================

                    salida.println("IMAGEN:" + base64);

                    System.out.println("IMAGEN ENVIADA");
                }
                // ===============================
                // SALIR
                // ===============================
                else if (opcion.equals("3")) {
                    System.out.println("DESCONECTANDO...");

                    socket.close();

                    break;
                } else {
                    System.out.println("OPCION INVALIDA");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
