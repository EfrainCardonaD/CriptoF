package org.cardona.cripto.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import org.cardona.cripto.dto.BlockchainReport;
import org.cardona.cripto.entity.Registro;
import org.cardona.cripto.repository.RegistroRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de gestionar la lógica de negocio de la blockchain.
 * Permite agregar registros, validar la integridad criptográfica de la cadena
 * y simular alteraciones.
 */
@Service
public class BlockchainService {

    private static final DateTimeFormatter HASH_TIMESTAMP_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private final RegistroRepository registroRepository;

    public BlockchainService(RegistroRepository registroRepository) {
        this.registroRepository = registroRepository;
    }

    /**
     * Agrega un nuevo registro (bloque) a la cadena asegurando que:
     * - Su hash previo referencie al último bloque existente.
     * - Se calcule y guarde el hash de su propio contenido.
     *
     * @param datos la información almacenada en el registro.
     */
    public void agregarRegistro(String datos) {
        Optional<Registro> ultimo = registroRepository.findTopByOrderByIdDesc();
        String prevHash = ultimo.map(Registro::getHashActual).orElse("0");

        LocalDateTime timestamp = LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
        Registro registro = new Registro(null, timestamp, datos, prevHash, "TEMP");
        Registro guardado = registroRepository.save(registro);

        String hashActual = calcularHashActual(guardado);
        guardado.setHashActual(hashActual);
        registroRepository.save(guardado);
    }

    /**
     * Devuelve todos los registros garantizando el orden por ID.
     *
     * @return lista de registros ordenada ascendentemente.
     */
    public List<Registro> obtenerTodos() {
        return registroRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    /**
     * Realiza un escaneo de toda la cadena verificando dos condiciones clave por cada bloque:
     * 1. Que su hash previo coincida exactamente con el hash actual del registro anterior.
     * 2. Que sus datos (timestamp, información, id, prevHash) no hayan sido alterados,
     *    recalculando su hash propio y comparándolo con el guardado.
     *
     * @return un objeto BlockchainReport detallando el estado de la validación.
     */
    public BlockchainReport verificarIntegridadDetallada() {
        List<Registro> registros = obtenerTodos();
        if (registros.isEmpty()) {
            return new BlockchainReport(true, null, "La cadena está vacía.", null, null, 0);
        }

        String prevHashEsperado = "0";
        int intactos = 0;

        for (Registro registro : registros) {
            if (!prevHashEsperado.equals(registro.getPrevHash())) {
                return new BlockchainReport(
                        false,
                        registro.getId(),
                        "Ruptura de cadena: El hash previo del registro no coincide con el hash del registro anterior.",
                        prevHashEsperado,
                        registro.getPrevHash(),
                        intactos
                );
            }

            String hashRecalculado = calcularHashActual(registro);
            if (!hashRecalculado.equals(registro.getHashActual())) {
                return new BlockchainReport(
                        false,
                        registro.getId(),
                        "Datos alterados: El hash recalculado no coincide con el hash almacenado.",
                        hashRecalculado,
                        registro.getHashActual(),
                        intactos
                );
            }

            prevHashEsperado = registro.getHashActual();
            intactos++;
        }

        return new BlockchainReport(true, null, "Todos los bloques están íntegros.", null, null, intactos);
    }

    /**
     * Versión simplificada que sólo retorna si la cadena es válida o no.
     *
     * @return true si la cadena es íntegra, de lo contrario false.
     */
    public boolean verificarIntegridad() {
        return verificarIntegridadDetallada().isValid();
    }

    /**
     * Inyecta una modificación fraudulenta y aleatoria en algún bloque de la base de datos
     * modificando sus "datos". Este altercado romperá la verificación en futuras comprobaciones.
     *
     * @return el registro que fue afectado, o null si la cadena está vacía.
     */
    public Registro simularAlteracion() {
        List<Registro> registros = obtenerTodos();
        if (registros.isEmpty()) {
            return null;
        }

        int index = ThreadLocalRandom.current().nextInt(registros.size());
        Registro registro = registros.get(index);
        registro.setDatos(registro.getDatos() + " [ALTERADO]");
        return registroRepository.save(registro);
    }

    /**
     * Elimina todos los bloques reseteando la blockchain al estado inicial.
     */
    public void limpiarRegistros() {
        registroRepository.deleteAll();
    }

    /**
     * Método propio para re-calcular el SHA-256 de un bloque específico combinando:
     * ID + Timestamp + Datos + Hash Previo.
     *
     * @param registro la entidad sobre la cual generar la huella criptográfica.
     * @return la firma SHA-256 en formato hexadecimal.
     */
    private String calcularHashActual(Registro registro) {
        String timestamp = registro.getTimestamp().format(HASH_TIMESTAMP_FORMAT);
        String cadena = registro.getId() + "|" + timestamp + "|" + registro.getDatos() + "|" + registro.getPrevHash();
        return HashUtil.calcularSHA256(cadena);
    }
}
