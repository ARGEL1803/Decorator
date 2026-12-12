package mx.solicitudes;

/** DECORADOR: descuento porcentual sobre lo acumulado hasta ese momento (por eso el orden importa). */
public class ConDescuento extends DecoradorAtencion {
    private final int porcentaje;

    public ConDescuento(Atencion envuelta, int porcentaje) {
        super(envuelta);
        if (porcentaje < 0 || porcentaje > 100) throw new IllegalArgumentException("Porcentaje inválido");
        this.porcentaje = porcentaje;
    }

    @Override public String descripcion() { return super.descripcion() + " + Descuento " + porcentaje + "%"; }
    @Override public double costo() { return super.costo() * (100 - porcentaje) / 100.0; }
}
