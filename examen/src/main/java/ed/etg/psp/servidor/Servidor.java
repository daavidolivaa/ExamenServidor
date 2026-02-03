package ed.etg.psp.servidor;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import ed.etg.psp.calculadora.Calculadora;
import ed.etg.psp.calculadora.ContadorEuros;
import ed.etg.psp.calculadora.GestorClientes;

public class Servidor {

    public static final String HOST = "localhost";
    public static final int PUERTO = 8080;
    public static final String MSG_ESCUCHA = "Servidor iniciado. Escuchando...";

    public static void main(String[] args) throws IOException {

        Calculadora calculadora = new Calculadora();
        ContadorEuros contador = new ContadorEuros();

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println(MSG_ESCUCHA);

            while (true) {
                Socket socket = serverSocket.accept();
                Thread hilo = new Thread(new GestorClientes(socket, calculadora, contador));
                hilo.start();

            }

        }

    }
}
