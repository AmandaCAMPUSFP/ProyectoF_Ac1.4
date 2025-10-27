package gimnasio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ExportadorCSV {

    public static void exportar(ArrayList<ReservaClase> reservas, String archivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            writer.write("ID;Socio;Clase;Estado\n");
            for (ReservaClase r : reservas) {
                writer.write(r.getId() + ";" +
                        Utils.escaparCSV(r.getSocio().getNombre() + " " + r.getSocio().getApellidos()) + ";" +
                        Utils.escaparCSV(r.getClase().getNombre()) + ";" +
                        r.getEstado() + "\n");
            }
            System.out.println("✅ CSV exportado: " + archivo);
        } catch (IOException e) {
            System.out.println("❌ Error CSV: " + e.getMessage());
        }
    }
}
