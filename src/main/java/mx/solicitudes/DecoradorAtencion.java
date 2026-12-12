package mx.solicitudes;

/** DECORADOR BASE: envuelve otra Atencion y delega por defecto. Cada subclase agrega una responsabilidad. */
public abstract class DecoradorAtencion implements Atencion {
    protected final Atencion envuelta;

    protected DecoradorAtencion(Atencion envuelta) {
        if (envuelta == null) throw new IllegalArgumentException("Se requiere una atención a decorar");
        this.envuelta = envuelta;
    }

    @Override public String descripcion() { return envuelta.descripcion(); }
    @Override public double costo() { return envuelta.costo(); }
}
