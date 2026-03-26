package com.testim.utils;

import java.io.File;
import java.nio.file.Files;

public class TempFileHelper {

    private TempFileHelper() {}

    /**
     * Crea un archivo .txt temporal con contenido de booking y lo marca para
     * borrado al salir de la JVM.
     *
     * @param ownerName Nombre del titular de la reserva (incluido en el contenido)
     * @return El {@link File} temporal creado
     */
    public static File createBookingDocument(String ownerName) {
        try {
            File tmp = File.createTempFile("booking_doc_", ".txt");
            tmp.deleteOnExit();
            Files.writeString(tmp.toPath(), "Booking document - " + ownerName);
            return tmp;
        } catch (Exception e) {
            throw new RuntimeException("No se pudo crear el archivo temporal de booking", e);
        }
    }
}
