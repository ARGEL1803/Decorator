package mx.solicitudes;

/** DECORADOR: entrega de copia certificada, agrega un cargo fijo de 25. */
public class ConCopiaCertificada extends DecoradorAtencion {
    public ConCopiaCertificada(Atencion envuelta) { super(envuelta); }
    @Override public String descripcion() { return super.descripcion() + " + Copia certificada"; }
    @Override public double costo() { return super.costo() + 25.0; }
}
