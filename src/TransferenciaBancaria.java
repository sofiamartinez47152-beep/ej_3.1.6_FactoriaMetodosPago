public class TransferenciaBancaria implements MetodoPago {
    @Override
    public String procesarPago(double monto){
        return "COMPROBANTE: Transferencia Bancaria | Monto pagado: $" +monto+ " (Sin recargo por transferencia directa).";
    }
}