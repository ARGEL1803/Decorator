package mx.solicitudes;

/** DECORADOR: atención prioritaria, agrega un cargo fijo de 30. */
public class AtencionUrgente extends DecoradorAtencion {
    public AtencionUrgente(Atencion envuelta) { super(envuelta); }
    @Override public String descripcion() { return super.descripcion() + " + Urgente"; }
    @Override public double costo() { return super.costo() + 30.0; }
}
