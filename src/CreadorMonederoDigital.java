public class CreadorMonederoDigital extends CreadorPago {
    @Override
    public MetodoPago crearMetodoPago() {
        return new MonederoDigital(); //Devuelve la pasarela de monedero digital
    }
    @Override
    public double obtenerMontoMinimo(){
        return 5.0; //Requisito mínimo de $5 para monedero
    }
}