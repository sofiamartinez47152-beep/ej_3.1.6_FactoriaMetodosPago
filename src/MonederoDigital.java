public class MonederoDigital implements MetodoPago {
    @Override
    public String procesarPago(double monto){
        return "COMPROBANTE: Monedero Digital | Monto pagado: $" +monto+ " (Pago procesado instantáneamente).";
    }
}