package com.uacm.gestion_dietoterapeutica.repository;

import com.uacm.gestion_dietoterapeutica.model.AsignacionMenu;
import java.util.List;

/**
 * Define la lógica personalizada para la Sábana de Producción.
 * Requerido para cumplir con el Indicador 8 de la certificación.
 */
public interface AsignacionMenuRepositoryCustom {
    List<AsignacionMenu> obtenerSabanaProduccion(String piso, String turno, String estado);
}