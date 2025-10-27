package gimnasio;

import java.util.ArrayList;
import java.util.Scanner;

public class MainFinal {
    public static void main(String[] args) {
        // Crear socios y clases de ejemplo
        Socio s1 = new Socio(1, "Juan", "García", 25, "juan@email.com");
        Socio s2 = new Socio(2, "Ana", "López", 30, "ana@email.com");

        Clase c1 = new Clase(1, "Yoga", "Carlos", "Lunes", 60, 20);
        Clase c2 = new Clase(2, "Spinning", "Laura", "Miércoles", 45, 15);

        // Crear reservas
        ArrayList<ReservaClase> reservas = new ArrayList<>();
        reservas.add(new ReservaClase(1, s1, c1, "Confirmada"));
        reservas.add(new ReservaClase(2, s2, c1, "Asistida"));
        reservas.add(new ReservaClase(3, s1, c2, "Cancelada"));

        Scanner sc = new Scanner(System.in);

        // Filtros
        System.out.println("Filtrar por estado (Confirmada/Cancelada/Asistida) o dejar vacío:");
        String estado = sc.nextLine();
        if (estado.isEmpty()) estado = null;

        ArrayList<ReservaClase> filtradas = Utils.filtrarReservas(reservas, estado, null, null);

        // Orden
        System.out.println("Ordenar por (id/socio/clase):");
        String criterio = sc.nextLine();
        Utils.ordenarReservas(filtradas, criterio);

        // Exportación
        String csvFile = Utils.nombreArchivo("reservas", "csv");
        ExportadorCSV.exportar(filtradas, csvFile);

        String xmlFile = Utils.nombreArchivo("reservas", "xml");
        ExportadorXML.exportar(filtradas, xmlFile);

        String jsonFile = Utils.nombreArchivo("reservas", "json");
        ExportadorJSON.exportar(filtradas, jsonFile);

        // Comprimir todo en ZIP
        String[] archivos = {csvFile, xmlFile, jsonFile};
        Utils.comprimirArchivos(Utils.nombreArchivo("exportaciones", "zip"), archivos);

        System.out.println("✅ Exportación completa finalizada.");
        sc.close();
    }
}
