public class CreadorTarjetaCredito extends CreadorPago {
    @Override
    public MetodoPago crearMetodoPago(){
        return new TarjetaCredito(); //Devuelve la pasarela de tarjeta
    }
    @Override
    public double obtenerMontoMinimo(){
        return 10.0; //Requisito mínimo de $10 para tarjeta
    }
}