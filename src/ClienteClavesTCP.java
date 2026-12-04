import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ClienteClavesTCP {

    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 5100);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner sc = new Scanner(System.in)) {

            System.out.println("Conectado al servicio de contraseñas.");

            boolean salir = false;
            while (!salir) {
                System.out.println();
                System.out.println("1. Evaluar contraseña");
                System.out.println("2. Generar contraseña");
                System.out.println("3. Salir");
                System.out.print("Elige una opción: ");
                String opcion = sc.nextLine();

                switch (opcion) {
                    case "1":
                        System.out.print("Introduce la contraseña a evaluar: ");
                        out.println("EVALUAR " + sc.nextLine());
                        System.out.println("Fortaleza: " + in.readLine());
                        break;
                    case "2":
                        System.out.print("Introduce la longitud (8-32): ");
                        out.println("GENERAR " + sc.nextLine());
                        System.out.println("Respuesta: " + in.readLine());
                        break;
                    case "3":
                        out.println("FIN");
                        System.out.println("Servidor: " + in.readLine());
                        salir = true;
                        break;
                }
            }
        } catch (IOException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}
