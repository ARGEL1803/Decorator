package mx.solicitudes;

/** DECORADOR: avisos por SMS durante el trámite, agrega un cargo fijo de 10. */
public class ConSeguimientoSms extends DecoradorAtencion {
    public ConSeguimientoSms(Atencion envuelta) { super(envuelta); }
    @Override public String descripcion() { return super.descripcion() + " + Seguimiento SMS"; }
    @Override public double costo() { return super.costo() + 10.0; }
}
