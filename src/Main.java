public class Main {
    public static void main(String[] args) {
        System.out.println("Prueba 1: Tarjeta de Crédito con monto válido ($100)");
        CreadorPago pago1 = new CreadorTarjetaCredito();
        pago1.procesarOrden(100.0);

        System.out.println("\nPrueba 2: Transferencia con monto insuficiente ($20, mínimo es $50)");
        CreadorPago pago2 = new CreadorTransferenciaBancaria();
        pago2.procesarOrden(20.0);

        System.out.println("\nPrueba 3: Monedero Digital con monto válido ($15)");
        CreadorPago pago3 = new CreadorMonederoDigital();
        pago3.procesarOrden(15.0);
    }
}