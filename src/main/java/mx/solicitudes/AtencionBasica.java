package mx.solicitudes;

/** COMPONENTE CONCRETO: la atención base. No se modifica cuando se agregan servicios. */
public class AtencionBasica implements Atencion {
    @Override public String descripcion() { return "Atención básica"; }
    @Override public double costo() { return 50.0; }
}
