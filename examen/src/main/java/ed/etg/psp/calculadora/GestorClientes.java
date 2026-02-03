package ed.etg.psp.calculadora;

import java.io.IOException;
import java.net.Socket;

import ed.etg.psp.common.Conexion;

public class GestorClientes implements Runnable {

    public static final String MSG_FINAL = "Resultado : %s | Coste %d";
    public static final String SPLIT = " ";
    public static final int INDEX_NUM1 = 0;
    public static final int OPERADOR = 1;
    public static final int INDEX_NUM2 = 2;

    private Socket socket;
    private Calculadora calculadora;
    private ContadorEuros contador;

    public GestorClientes(Socket socket, Calculadora calculadora, ContadorEuros contador) {
    }

    @Override
    public void run() {
        try {
            String operacion = Conexion.recibir(socket);
            String[] partes = operacion.trim().split(SPLIT);

            String num1 = partes[INDEX_NUM1];
            String operador = partes[OPERADOR];
            String num2 = partes[INDEX_NUM2];

            String resultado = calculadora.calcular(num1, operador, num2);
            int CosteTotal = contador.sumarOperacion();
            String msgFinal = String.format(MSG_FINAL, resultado, CosteTotal);
            Conexion.enviar(msgFinal, socket);

        } catch (Exception e) {
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }

}
