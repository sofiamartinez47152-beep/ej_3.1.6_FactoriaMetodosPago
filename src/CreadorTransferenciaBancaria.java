public class CreadorTransferenciaBancaria extends CreadorPago {
    @Override
    public MetodoPago crearMetodoPago() {
        return new TransferenciaBancaria(); //Devuelve la pasarela de transferencia
    }
    @Override
    public double obtenerMontoMinimo() {
        return 50.0; //Requisito mínimo de $50 para transferencia
    }
}