package ed.etg.psp.calculadora;

public class Calculadora {

    public static final String OPERACION_SUMA = "+";
    public static final String OPERACION_RESTA = "-";
    public static final String OPERACION_MULTIPLICACION = "*";
    public static final String OPERACION_DIVISION = "/";
    public static final String MSG_KO = "KO";

    public String calcular(String num1, String operador, String num2) {
        try {
            double n1 = Double.parseDouble(num1);
            double n2 = Double.parseDouble(num2);

            return switch (operador) {
                case OPERACION_SUMA ->
                    String.valueOf(n1 + n2);

                default ->
                    MSG_KO;
            };

        } catch (NumberFormatException e) {
            return MSG_KO;
        }
    }

}
