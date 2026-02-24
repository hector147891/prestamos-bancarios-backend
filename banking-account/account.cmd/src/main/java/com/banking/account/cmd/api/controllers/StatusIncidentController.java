package com.banking.account.cmd.api.controllers;

import com.banking.account.cmd.api.command.StatusIncidentCommand;
import com.banking.account.common.dto.BaseResponse;
import com.banking.cqrs.core.exceptions.AggregateNotFoundException;
import com.banking.cqrs.core.infrastructure.CommandDispatcher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.MessageFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping("/command/api/v1/upload")
public class StatusIncidentController {
    private final Logger logger = Logger.getLogger(StatusIncidentController.class.getName());

    @Autowired
    private CommandDispatcher commandDispatcher;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<?> upload(
            @RequestParam(value="archivo", required = false) MultipartFile archivo,
            @RequestParam("id") String id,
            @RequestParam("estado") String estado) {

        Map<String, Object> response = new HashMap<>();

        try {
            // Crear el directorio si no existe
            String uploadDir = "uploads/incidencias/";
            Path rutaDirectorio = Paths.get(uploadDir);
            if (!Files.exists(rutaDirectorio)) {
                Files.createDirectories(rutaDirectorio);
            }

            // Crear objeto StatusIncidentCommand
            StatusIncidentCommand command = new StatusIncidentCommand();
            command.setId(id);
            command.setEstado(estado);

            if (archivo != null && !archivo.isEmpty()) {
                // Guardar la imagen con un nombre único
                String nombreArchivo = UUID.randomUUID().toString() + "_" + archivo.getOriginalFilename().replace(" ", "");
                Path rutaArchivo = rutaDirectorio.resolve(nombreArchivo).toAbsolutePath();

                // Guardar la imagen en el servidor
                Files.copy(archivo.getInputStream(), rutaArchivo);

                // Eliminar imagen anterior si existe
                String nombreAnterior = switch (command.getEstado()) {
                    case "abierto" -> command.getAbiertoEvidencia();
                    case "pendiente" -> command.getPendienteEvidencia();
                    case "cerrado" -> command.getCerradoEvidencia();
                    default -> "";
                };

                if (nombreAnterior != null && !nombreAnterior.isEmpty()) {
                    Path rutaArchivoAnterior = Paths.get(uploadDir).resolve(nombreAnterior).toAbsolutePath();
                    File archivoFotoAnterior = rutaArchivoAnterior.toFile();
                    if (archivoFotoAnterior.exists() && archivoFotoAnterior.canRead()) {
                        archivoFotoAnterior.delete();
                    }
                }

                // Guardar nueva evidencia en el objeto
                switch (command.getEstado()) {
                    case "abierto" -> command.setAbiertoEvidencia(nombreArchivo);
                    case "pendiente" -> command.setPendienteEvidencia(nombreArchivo);
                    case "cerrado" -> command.setCerradoEvidencia(nombreArchivo);
                }

                response.put("Incidencia", command);
                response.put("mensaje", "Imagen subida correctamente: " + nombreArchivo);
                response.put("ruta", rutaArchivo.toString());
            } else {
                response.put("mensaje", "No se envió ningún archivo, pero el estado fue actualizado.");
            }

            // Actualizar fechas según el estado
            switch (command.getEstado()) {
                case "abierto" -> command.setFechaAbierto(new Date());
                case "pendiente" -> command.setFechaPendiente(new Date());
                case "cerrado" -> command.setFechaCerrado(new Date());
            }

            // Enviar el comando a CQRS
            commandDispatcher.send(command);

            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (IOException e) {
            response.put("message", "Error al procesar la imagen.");
            response.put("error", e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (IllegalStateException | AggregateNotFoundException e) {
            logger.log(Level.WARNING, "El cliente envió un request con errores: " + e.toString());
            return new ResponseEntity<>(new BaseResponse(e.toString()), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            var safeErrorMessage = MessageFormat.format("Errores mientras procesaba el request {0}", id);
            return new ResponseEntity<>(new BaseResponse(safeErrorMessage), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
