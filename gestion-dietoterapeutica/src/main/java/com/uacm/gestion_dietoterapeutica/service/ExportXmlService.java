package com.uacm.gestion_dietoterapeutica.service;

import com.uacm.gestion_dietoterapeutica.model.Paciente;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import org.springframework.stereotype.Service;
import java.io.StringWriter;

@Service
public class ExportXmlService {

    public String generarExpedienteXml(Paciente paciente) {
        try {
            // Creamos el contexto de JAXB para la clase Paciente
            JAXBContext context = JAXBContext.newInstance(Paciente.class);
            Marshaller marshaller = context.createMarshaller();

            // Configuramos para que el XML sea legible (con sangrías)
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);

            StringWriter sw = new StringWriter();
            marshaller.marshal(paciente, sw);

            return sw.toString();
        } catch (Exception e) {
            return "<?xml version='1.0'?><error>No se pudo generar el XML: " + e.getMessage() + "</error>";
        }
    }
}