/**
 * Clase CTarjeta
 * CTarjeta Representa una tarjeta, la cual se le debe ingresar una cantidad de dinero para despues pagar
 *
 * @author Juan
 * @version 1.0
 */


public class CTarjeta {
    double saldo = 0;


    /**
     * Metodo principal de prueba y depuracion
     *
     * @param args argumentos de linea de comandos
     */

    public static void main(String[] args) {
        // Depuracion, se para siempre
        CTarjeta miTarjeta = new CTarjeta();

        System.out.println("Saldo inicial: " + miTarjeta.saldo);

        // Depuracion, provoca una para por que se intenta una recarga negativo o menor a 0
        miTarjeta.recargar(-50);

        miTarjeta.recargar(100);
        miTarjeta.recargar(200);

        // Depuracion, Se para al tercer ingreso
        miTarjeta.recargar(300);
        System.out.println("Saldo tras recargas: " + miTarjeta.saldo);
        miTarjeta.pagar(100);
        System.out.println("Saldo final: " + miTarjeta.saldo);
    }


    /**
     * Ingresa x cantidad a la tarjeta
     *
     * @param cantidad (Cantidad de dinero que se ingresa en la tarjeta)
     * @return codigo de error (0 = correcto, 1 = negativo, 2 = error caja blanca o "Especial")
     */

    public int recargar(double cantidad) {
        int codigo;
        if (cantidad < 0) {
            System.out.println("No se puede recargar una cantidad negativa");
            codigo = 1;
        } else if (cantidad == -5) {
            System.out.println("Error especial para pruebas");
            codigo = 2;
        } else {
            saldo = saldo + cantidad;
            codigo = 0;
        }
        return codigo;
    }

    /**
     * Pagar o Sacar x cantidad disponible de la tarjeta
     *
     * @param cantidad (Cantidad que se va a pagar)
     */
    public void pagar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("No se puede pagar una cantidad negativa");
        } else if (cantidad > saldo) {
            System.out.println("Saldo insuficiente");
        } else {
        }
    }
}
