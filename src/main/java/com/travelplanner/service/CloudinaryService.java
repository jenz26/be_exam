package com.travelplanner.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.Uploader;
import com.travelplanner.exception.CaricamentoFotoException;
import com.travelplanner.exception.CloudinaryNonConfiguratoException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

@Service
public class CloudinaryService {

    private static final long MAX_BYTES = 2 * 1024 * 1024;
    private final Uploader uploader;
    private final boolean configurato;

    public CloudinaryService(Cloudinary cloudinary) {
        this.uploader = cloudinary.uploader();
        this.configurato = presente(cloudinary.config.cloudName)
                && presente(cloudinary.config.apiKey)
                && presente(cloudinary.config.apiSecret);
    }

    public String caricaFoto(Long userId, MultipartFile foto) {
        byte[] contenuto = leggiFoto(foto);

        if (!this.configurato) {
            throw new CloudinaryNonConfiguratoException();
        }

        // L'ID viene dal server: l'utente non sceglie quale immagine sostituire.
        Map<String, Object> opzioni = Map.of(
                "resource_type", "image",
                "allowed_formats", List.of("jpg", "png"),
                "asset_folder", "travel-planner-corso/profili",
                "public_id", "travel-planner-corso/profili/utente-" + userId,
                "overwrite", true,
                "invalidate", true
        );

        Map<?, ?> risultato;
        try {
            risultato = this.uploader.upload(contenuto, opzioni);
        } catch (IOException | RuntimeException errore) {
            // Non inoltriamo al client messaggi del provider o dettagli delle credenziali.
            throw new CaricamentoFotoException();
        }

        if (risultato == null || !(risultato.get("secure_url") instanceof String url)) {
            throw new CaricamentoFotoException();
        }
        if (!url.startsWith("https://") || url.length() > 2048) {
            throw new CaricamentoFotoException();
        }
        return url;
    }

    private byte[] leggiFoto(MultipartFile foto) {
        if (foto == null || foto.isEmpty()) {
            throw new IllegalArgumentException("Seleziona una foto non vuota.");
        }
        if (foto.getSize() > MAX_BYTES) {
            throw new MaxUploadSizeExceededException(MAX_BYTES);
        }

        try {
            byte[] dati = foto.getBytes();
            // Java riconosce il formato dai primi byte. Cloudinary verifica il file completo.
            String tipo = URLConnection.guessContentTypeFromStream(new ByteArrayInputStream(dati));
            if (!"image/jpeg".equals(tipo) && !"image/png".equals(tipo)) {
                throw new IllegalArgumentException("Sono consentite soltanto foto JPEG o PNG.");
            }
            return dati;
        } catch (IOException errore) {
            throw new IllegalArgumentException("Impossibile leggere la foto.");
        }
    }

    private boolean presente(String valore) {
        return valore != null && !valore.isBlank();
    }
}
