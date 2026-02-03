package ed.etg.psp.cliente;

import java.io.IOException;
import java.net.Socket;

import ed.etg.psp.common.Conexion;
import ed.etg.psp.servidor.Servidor;

public class Cliente {

    public static final int INDEX_PETICION = 0;
    public static final String MSG_RESPUESTA = "Servidor responde: %s";

    public static void main(String[] args) throws IOException {

        String peticion = args[INDEX_PETICION].trim();
        try (Socket socket = new Socket(Servidor.HOST, Servidor.PUERTO)) {
            Conexion.enviar(peticion, socket);
            String respuesta = Conexion.recibir(socket);
            System.out.println(String.format(MSG_RESPUESTA, respuesta));

        }
    }

}
