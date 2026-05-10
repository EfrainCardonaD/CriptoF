package org.cardona.cripto.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Utilidad criptográfica para la generación de hashes usando el algoritmo SHA-256.
 * Esta clase no permite ser instanciada, exponiendo únicamente métodos estáticos.
 */
public final class HashUtil {

    private HashUtil() {
    }

    /**
     * Calcula el hash SHA-256 de una cadena de texto de entrada.
     *
     * @param entrada la cadena original que se desea hashear.
     * @return el hash en formato de cadena hexadecimal.
     * @throws IllegalStateException si el entorno no soporta el algoritmo SHA-256.
     */
    public static String calcularSHA256(String entrada) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(entrada.getBytes(StandardCharsets.UTF_8));
            return toHex(hash);
        } catch (NoSuchAlgorithmException ex) {
            throw new IllegalStateException("SHA-256 no disponible", ex);
        }
    }

    /**
     * Convierte un arreglo de bytes en su representación hexadecimal en forma de texto.
     *
     * @param bytes la colección de bytes a convertir.
     * @return cadena string representando la secuencia hexadecimal.
     */
    private static String toHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
