import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorClavesTCP {

    public static void main(String[] args) {
        final int PUERTO = 5100;

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("ServidorClavesTCP escuchando en el puerto " + PUERTO + "...");

            while (true) {
                try (Socket socket = serverSocket.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                    System.out.println("Cliente conectado desde " + socket.getInetAddress().getHostAddress());

                    boolean fin = false;
                    String linea;
                    while (!fin && (linea = in.readLine()) != null) {
                        // Separar comando y parámetro
                        String[] partes = linea.split(" ", 2);
                        String comando = partes[0];

                        if (comando.equals("FIN")) {
                            fin = true;
                            out.println("ADIOS");
                        } else if (comando.equals("EVALUAR")) {
                            out.println(evaluar(partes[1]));
                        } else if (comando.equals("GENERAR")) {
                            out.println(generar(partes[1]));
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Devuelve FUERTE, MEDIA o DEBIL según la contraseña
    private static String evaluar(String password) {
        boolean mayuscula = false;
        boolean minuscula = false;
        boolean digito = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) {
                mayuscula = true;
            } else if (Character.isLowerCase(c)) {
                minuscula = true;
            } else if (Character.isDigit(c)) {
                digito = true;
            }
        }

        if (password.length() >= 8 && mayuscula && minuscula && digito) {
            return "FUERTE";
        } else if (password.length() >= 6) {
            return "MEDIA";
        } else {
            return "DEBIL";
        }
    }

    // Genera una contraseña
    private static String generar(String parametro) {
        final String CARACTERES = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        int longitud;

        try {
            longitud = Integer.parseInt(parametro.trim());
        } catch (NumberFormatException e) {
            return "ERROR_PARAMETRO";
        }

        if (longitud < 8 || longitud > 32) {
            return "ERROR_PARAMETRO";
        }

        StringBuilder clave = new StringBuilder();
        for (int i = 0; i < longitud; i++) {
            int posicion = (int) (Math.random() * CARACTERES.length());
            clave.append(CARACTERES.charAt(posicion));
        }
        return clave.toString();
    }
}
