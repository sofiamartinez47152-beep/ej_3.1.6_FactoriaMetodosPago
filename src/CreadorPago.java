public abstract class CreadorPago {
    public abstract MetodoPago crearMetodoPago(); //Metodo fábrica: Las subclases deciden qué pasarela instanciar
    public abstract double obtenerMontoMinimo(); //Define el requisito mínimo de cada pasarela

    //Lógica central que valida el monto mínimo antes de proceder con el cobro
    public void procesarOrden(double monto) {
        //Restricción: La factoría valida que el monto cumpla con el mínimo requerido
        if(monto < obtenerMontoMinimo()){
            System.out.println("Error de validación: El monto ($" +monto+ ") es inferior al mínimo requerido para esta pasarela ($" +obtenerMontoMinimo()+ ").");
            return;
        }
        MetodoPago metodo = crearMetodoPago(); //Pide el objeto a la fábrica correspondiente
        String comprobante = metodo.procesarPago(monto); //Procesa el pago y obtiene el comprobante
        System.out.println(comprobante); //Muestra el comprobante de transacción
    }
}