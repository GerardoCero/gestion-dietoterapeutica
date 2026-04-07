package com.uacm.gestion_dietoterapeutica.repository;

import com.uacm.gestion_dietoterapeutica.model.AsignacionMenu;
import com.uacm.gestion_dietoterapeutica.model.Ingreso;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import java.util.ArrayList;
import java.util.List;

public class AsignacionMenuRepositoryCustomImpl implements AsignacionMenuRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<AsignacionMenu> obtenerSabanaProduccion(String piso, String turno, String estado) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<AsignacionMenu> query = cb.createQuery(AsignacionMenu.class);
        Root<AsignacionMenu> root = query.from(AsignacionMenu.class);

        // Resolvemos la impedancia uniendo con la tabla de Ingreso (piso/cama)
        Join<AsignacionMenu, Ingreso> ingresoJoin = root.join("ingreso");

        List<Predicate> predicates = new ArrayList<>();

        // Construcción dinámica de la consulta
        if (piso != null && !piso.isEmpty()) {
            predicates.add(cb.equal(ingresoJoin.get("piso"), piso));
        }
        if (turno != null && !turno.isEmpty()) {
            predicates.add(cb.equal(root.get("turno"), turno));
        }
        if (estado != null && !estado.isEmpty()) {
            predicates.add(cb.equal(root.get("estado"), estado));
        }

        query.where(predicates.toArray(new Predicate[0]));
        query.orderBy(cb.asc(ingresoJoin.get("cama")));

        return entityManager.createQuery(query).getResultList();
    }
}