package gimnasio;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Utils {

    // Filtrar reservas por estado, socio o clase
    public static ArrayList<ReservaClase> filtrarReservas(ArrayList<ReservaClase> lista, String estado, Integer idSocio, Integer idClase) {
        ArrayList<ReservaClase> filtradas = new ArrayList<>();
        for (ReservaClase r : lista) {
            boolean ok = true;
            if (estado != null && !r.getEstado().equalsIgnoreCase(estado)) ok = false;
            if (idSocio != null && r.getSocio().getId() != idSocio) ok = false;
            if (idClase != null && r.getClase().getId() != idClase) ok = false;
            if (ok) filtradas.add(r);
        }
        return filtradas;
    }

    // Ordenar por id, socio o clase
    public static void ordenarReservas(ArrayList<ReservaClase> lista, String criterio) {
        switch (criterio.toLowerCase()) {
            case "id":
                lista.sort(Comparator.comparingInt(ReservaClase::getId));
                break;
            case "socio":
                lista.sort(Comparator.comparing(r -> r.getSocio().getNombre()));
                break;
            case "clase":
                lista.sort(Comparator.comparing(r -> r.getClase().getNombre()));
                break;
        }
    }

    // Generar nombre de archivo con timestamp
    public static String nombreArchivo(String base, String extension) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
        String timestamp = sdf.format(new Date());
        return base + "_" + timestamp + "." + extension;
    }

    // Comprimir archivos en ZIP
    public static void comprimirArchivos(String zipNombre, String[] archivos) {
        try (ZipOutputStream zipOut = new ZipOutputStream(new FileOutputStream(zipNombre))) {
            for (String path : archivos) {
                File fileToZip = new File(path);
                try (FileInputStream fis = new FileInputStream(fileToZip)) {
                    ZipEntry zipEntry = new ZipEntry(fileToZip.getName());
                    zipOut.putNextEntry(zipEntry);

                    byte[] bytes = new byte[1024];
                    int length;
                    while ((length = fis.read(bytes)) >= 0) {
                        zipOut.write(bytes, 0, length);
                    }
                }
            }
            System.out.println("✅ Archivos comprimidos en " + zipNombre);
        } catch (IOException e) {
            System.out.println("❌ Error al comprimir: " + e.getMessage());
        }
    }

    // Escapar CSV
    public static String escaparCSV(String texto) {
        if (texto.contains(";") || texto.contains("\"")) {
            return "\"" + texto.replace("\"", "\"\"") + "\"";
        }
        return texto;
    }

    // Escapar XML
    public static String escaparXML(String texto) {
        return texto.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }

    // Escapar JSON
    public static String escaparJSON(String texto) {
        return texto.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n");
    }
}
