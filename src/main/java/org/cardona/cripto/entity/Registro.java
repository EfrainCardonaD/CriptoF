package org.cardona.cripto.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa un bloque dentro de la cadena (Blockchain).
 * Cada registro almacena los datos, su sello de tiempo, su propio hash
 * y la referencia criptográfica (prevHash) al registro anterior.
 */
@Entity
@Table(name = "registro")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Registro {

    /**
     * Identificador único auto-generado por la base de datos.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    /**
     * Fecha y hora exacta de la creación del registro (truncado a segundos).
     */
    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    /**
     * La información o payload que se está asegurando criptográficamente.
     */
    @Column(name = "datos", nullable = false, length = 500)
    private String datos;

    /**
     * Hash SHA-256 perteneciente al bloque que le precede en la cadena.
     */
    @Column(name = "prev_hash", nullable = false, length = 64)
    private String prevHash;

    /**
     * Hash SHA-256 de este bloque en sí mismo (ID + Timestamp + Datos + prevHash).
     */
    @Column(name = "hash_actual", nullable = false, length = 64)
    private String hashActual;
}
