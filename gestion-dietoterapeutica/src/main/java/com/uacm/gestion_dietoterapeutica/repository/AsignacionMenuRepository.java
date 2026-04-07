package com.uacm.gestion_dietoterapeutica.repository;

import com.uacm.gestion_dietoterapeutica.model.AsignacionMenu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface AsignacionMenuRepository extends JpaRepository<AsignacionMenu, Long>, AsignacionMenuRepositoryCustom {

    /**
     * INDICADOR 7 (Actualizar):
     * Implementa la lógica del CU-06 (Ayuno Clínico) para cancelar dietas masivamente.
     */
    @Modifying
    @Transactional
    @Query("UPDATE AsignacionMenu a SET a.estado = 'CANCELADO_POR_AYUNO' " +
            "WHERE a.ingreso.idIngreso = :idIngreso AND a.estado = 'PENDIENTE'")
    int cancelarMenusPorAyuno(@Param("idIngreso") Long idIngreso);

    /**
     * INDICADOR 7 (Remover):
     * Elimina registros de asignación que no se concretaron para limpieza de BD.
     */
    @Modifying
    @Transactional
    @Query("DELETE FROM AsignacionMenu a WHERE a.ingreso.idIngreso = :idIngreso AND a.estado = 'PENDIENTE'")
    void eliminarMenusInactivos(@Param("idIngreso") Long idIngreso);
}