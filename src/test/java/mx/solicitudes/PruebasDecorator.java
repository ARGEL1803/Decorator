package mx.solicitudes;

/** Pruebas de comprobación del Decorator (sin dependencias externas). */
public class PruebasDecorator {
    public static void main(String[] args) {
        probarComponenteBase();
        probarDecoradoresSeCombinan();
        probarOrdenAfectaCostoYDescripcion();
        probarInterfazComun();
        probarValidaciones();
        System.out.println("OK: Todas las pruebas de Decorator pasaron correctamente.");
    }

    private static void probarComponenteBase() {
        Atencion a = new AtencionBasica();
        comprobar(a.descripcion().equals("Atención básica") && a.costo() == 50.0, "Componente base incorrecto");
    }

    private static void probarDecoradoresSeCombinan() {
        Atencion a = new ConCopiaCertificada(new ConSeguimientoSms(new AtencionUrgente(new AtencionBasica())));
        comprobar(a.costo() == 115.0, "Costo combinado incorrecto: " + a.costo());
        comprobar(a.descripcion().equals("Atención básica + Urgente + Seguimiento SMS + Copia certificada"),
                "Descripción combinada incorrecta: " + a.descripcion());
    }

    private static void probarOrdenAfectaCostoYDescripcion() {
        Atencion antes = new AtencionUrgente(new ConDescuento(new AtencionBasica(), 10));
        Atencion despues = new ConDescuento(new AtencionUrgente(new AtencionBasica()), 10);
        comprobar(antes.costo() == 75.0 && despues.costo() == 72.0, "El orden debió cambiar el costo");
        Atencion x = new ConSeguimientoSms(new ConCopiaCertificada(new AtencionBasica()));
        Atencion y = new ConCopiaCertificada(new ConSeguimientoSms(new AtencionBasica()));
        comprobar(x.costo() == y.costo() && !x.descripcion().equals(y.descripcion()),
                "Mismo costo (cargos fijos) pero distinta descripción");
    }

    private static void probarInterfazComun() {
        Atencion a = new AtencionUrgente(new AtencionBasica());
        comprobar(a instanceof DecoradorAtencion && a instanceof Atencion, "Los decoradores deben ser Atencion");
    }

    private static void probarValidaciones() {
        int fallos = 0;
        try { new AtencionUrgente(null); } catch (IllegalArgumentException e) { fallos++; }
        try { new ConDescuento(new AtencionBasica(), 150); } catch (IllegalArgumentException e) { fallos++; }
        comprobar(fallos == 2, "Faltan validaciones");
    }

    private static void comprobar(boolean condicion, String mensaje) {
        if (!condicion) throw new AssertionError(mensaje);
    }
}
