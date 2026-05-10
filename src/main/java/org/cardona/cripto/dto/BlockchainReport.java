package org.cardona.cripto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Objeto de Transferencia de Datos (DTO) que consolida los resultados
 * al ejecutar un proceso de auditoría/verificación en la blockchain.
 */
@Data
@AllArgsConstructor
public class BlockchainReport {
    /**
     * Indica si la cadena de bloques es criptográficamente válida en su totalidad.
     */
    private boolean valid;

    /**
     * Identificador del bloque donde se generó el primer fallo, si existiera.
     */
    private Long idFallo;

    /**
     * Descripción textual sobre la causa de una posible alerta o inconsistencia (por ejemplo: "Datos alterados").
     */
    private String razon;

    /**
     * Hash que se esperaba según los cálculos en base al algoritmo o modelo encadenado.
     */
    private String hashEsperado;

    /**
     * Hash actualmente registrado en la base de datos y que genera conflicto.
     */
    private String hashEncontrado;

    /**
     * Número de bloques que pasaron exitosamente la revisión antes de un fallo o completando la cadena.
     */
    private int bloquesIntactos;
}
