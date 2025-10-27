package gimnasio;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ExportadorXML {

    public static void exportar(ArrayList<ReservaClase> reservas, String archivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            writer.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
            writer.write("<gimnasio>\n");
            writer.write("  <metadata>\n");
            writer.write("    <fecha>" + java.time.LocalDate.now() + "</fecha>\n");
            writer.write("    <totalReservas>" + reservas.size() + "</totalReservas>\n");
            writer.write("  </metadata>\n");
            writer.write("  <reservas>\n");
            for (ReservaClase r : reservas) {
                writer.write("    <reserva id=\"" + r.getId() + "\">\n");
                writer.write("      <socio>\n");
                writer.write("        <nombre>" + Utils.escaparXML(r.getSocio().getNombre()) + "</nombre>\n");
                writer.write("        <apellidos>" + Utils.escaparXML(r.getSocio().getApellidos()) + "</apellidos>\n");
                writer.write("      </socio>\n");
                writer.write("      <clase>\n");
                writer.write("        <nombre>" + Utils.escaparXML(r.getClase().getNombre()) + "</nombre>\n");
                writer.write("        <instructor>" + Utils.escaparXML(r.getClase().getInstructor()) + "</instructor>\n");
                writer.write("      </clase>\n");
                writer.write("      <estado>" + r.getEstado() + "</estado>\n");
                writer.write("    </reserva>\n");
            }
            writer.write("  </reservas>\n");
            writer.write("</gimnasio>\n");
            System.out.println("✅ XML exportado: " + archivo);
        } catch (IOException e) {
            System.out.println("❌ Error XML: " + e.getMessage());
        }
    }
}
