package org.cardona.cripto.repository;

import java.util.Optional;
import org.cardona.cripto.entity.Registro;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio de datos para la entidad Registro.
 * Encapsula el acceso a la base de datos permitiendo realizar consultas a los bloques de la cadena.
 */
public interface RegistroRepository extends JpaRepository<Registro, Long> {

    /**
     * Recupera el último registro almacenado en base al orden descendente por ID.
     * Útil para enlazar el hash previo al insertar un nuevo bloque en la cadena.
     *
     * @return un Optional conteniendo el último registro, o vacío si no hay datos.
     */
    Optional<Registro> findTopByOrderByIdDesc();
}
