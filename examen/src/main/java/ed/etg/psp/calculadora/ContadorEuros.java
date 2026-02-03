package ed.etg.psp.calculadora;

import lombok.Getter;

@Getter
public class ContadorEuros {

    private int totalEuros = 0;

    public synchronized int sumarOperacion() {
        totalEuros++;
        return totalEuros;
    }

}
