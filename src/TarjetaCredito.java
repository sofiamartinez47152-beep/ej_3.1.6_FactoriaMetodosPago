public class TarjetaCredito implements MetodoPago {
    @Override
    public String procesarPago(double monto){
        double totalConRecargo = monto * 1.05; //5% de recargo por uso de tarjeta
        return "COMPROBANTE: Tarjeta de Crédito | Monto base: $" +monto+ " | Total con recargo (5%): $" +totalConRecargo;
    }
}