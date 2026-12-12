package mx.solicitudes;

import java.util.Locale;

/** Demostración: decoradores combinados dinámicamente y en distinto orden. */
public class Aplicacion {
    public static void main(String[] args) {
        System.out.println("=== Servicios de atención — Demostración Decorator ===");

        System.out.println("\n--- 1. Componente sin decorar ---");
        mostrar(new AtencionBasica());

        System.out.println("\n--- 2. Decoradores combinados (sin una subclase por combinación) ---");
        mostrar(new AtencionUrgente(new AtencionBasica()));
        mostrar(new ConSeguimientoSms(new AtencionUrgente(new AtencionBasica())));
        mostrar(new ConCopiaCertificada(new ConSeguimientoSms(new AtencionUrgente(new AtencionBasica()))));

        System.out.println("\n--- 3. El ORDEN de los decoradores cambia el resultado observable ---");
        System.out.println("Descuento 10% aplicado ANTES del cargo urgente:");
        mostrar(new AtencionUrgente(new ConDescuento(new AtencionBasica(), 10)));
        System.out.println("Descuento 10% aplicado DESPUÉS del cargo urgente:");
        mostrar(new ConDescuento(new AtencionUrgente(new AtencionBasica()), 10));

        System.out.println("\n--- 4. Mismos decoradores, distinto orden de descripción ---");
        mostrar(new ConSeguimientoSms(new ConCopiaCertificada(new AtencionBasica())));
        mostrar(new ConCopiaCertificada(new ConSeguimientoSms(new AtencionBasica())));
    }

    private static void mostrar(Atencion atencion) {
        System.out.println(String.format(Locale.ROOT, "  %s -> $%.2f", atencion.descripcion(), atencion.costo()));
    }
}
