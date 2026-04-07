package com.uacm.gestion_dietoterapeutica.model;


/**
 * Define los estados clínicos para automatizar la logística (CU-17 y CU-18).
 */
public enum EstatusIngreso {
    ACTIVO,   // El paciente requiere atención dietética inmediata.
    ALTA,     // Dispara la cancelación de charolas en el comedor.
    TRASLADO  // Notifica al personal para mover la dieta a otro piso.
}