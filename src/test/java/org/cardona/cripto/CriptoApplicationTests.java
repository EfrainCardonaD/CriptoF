package org.cardona.cripto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.cardona.cripto.service.HashUtil;
import org.junit.jupiter.api.Test;

class CriptoApplicationTests {

    @Test
    void calculaHashSha256() {
        String hash = HashUtil.calcularSHA256("bloque-1");
        assertEquals(64, hash.length());
    }

}
