package com.uacm.gestion_dietoterapeutica.service;

import com.uacm.gestion_dietoterapeutica.model.Ingreso;
import com.uacm.gestion_dietoterapeutica.model.Platillo;
import com.uacm.gestion_dietoterapeutica.model.Ingrediente;
import com.uacm.gestion_dietoterapeutica.model.RestriccionMedica;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GlobalValidationService {

    public String validarSeguridadAlimentaria(Ingreso ingreso, Platillo platillo) {
        // Ahora getRestricciones() ya no saldrá en rojo
        List<RestriccionMedica> restricciones = ingreso.getRestricciones();

        if (restricciones == null || platillo.getIngredientes() == null) {
            return null;
        }

        for (RestriccionMedica res : restricciones) {
            String alerta = res.getDescripcion().toLowerCase();
            for (Ingrediente ing : platillo.getIngredientes()) {
                if (alerta.contains(ing.getNombre().toLowerCase())) {
                    return "⚠️ ALERTA MÉDICA: El paciente es alérgico a " + res.getDescripcion() +
                            " y el platillo contiene " + ing.getNombre();
                }
            }
        }
        return null;
    }
}