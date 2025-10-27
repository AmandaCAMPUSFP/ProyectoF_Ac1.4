package gimnasio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ExportadorJSON {

    public static void exportar(ArrayList<ReservaClase> reservas, String archivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            writer.write("{\n  \"gimnasio\": {\n");
            writer.write("    \"metadata\": {\n");
            writer.write("      \"fecha\": \"" + java.time.LocalDate.now() + "\",\n");
            writer.write("      \"totalReservas\": " + reservas.size() + "\n");
            writer.write("    },\n    \"reservas\": [\n");
            for (int i = 0; i < reservas.size(); i++) {
                ReservaClase r = reservas.get(i);
                writer.write("      {\n");
                writer.write("        \"id\": " + r.getId() + ",\n");
                writer.write("        \"socio\": \"" + Utils.escaparJSON(r.getSocio().getNombre() + " " + r.getSocio().getApellidos()) + "\",\n");
                writer.write("        \"clase\": \"" + Utils.escaparJSON(r.getClase().getNombre()) + "\",\n");
                writer.write("        \"estado\": \"" + r.getEstado() + "\"\n");
                writer.write("      }" + (i < reservas.size()-1 ? "," : "") + "\n");
            }
            writer.write("    ]\n  }\n}\n");
            System.out.println("✅ JSON exportado: " + archivo);
        } catch (IOException e) {
            System.out.println("❌ Error JSON: " + e.getMessage());
        }
    }
}
