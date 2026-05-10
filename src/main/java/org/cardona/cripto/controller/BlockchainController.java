package org.cardona.cripto.controller;

import org.cardona.cripto.entity.Registro;
import org.cardona.cripto.service.BlockchainService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Controlador principal para las operaciones de la Blockchain.
 * Gestiona el enrutamiento y la interacción entre la vista (HTML) y la capa de servicios.
 */
@Controller
@RequestMapping("/")
public class BlockchainController {

    private final BlockchainService blockchainService;

    public BlockchainController(BlockchainService blockchainService) {
        this.blockchainService = blockchainService;
    }

    /**
     * Muestra la página principal con todos los registros actuales.
     * @param model modelo de datos de Spring MVC.
     * @return el nombre de la plantilla inicial.
     */
    @GetMapping
    public String index(Model model) {
        model.addAttribute("registros", blockchainService.obtenerTodos());
        return "index";
    }

    /**
     * Agrega un nuevo registro y redirecciona a la página principal.
     * @param datos la información a guardar en la blockchain.
     * @return redirección a la ruta raíz.
     */
    @PostMapping("/agregar")
    public String agregar(@RequestParam("datos") String datos) {
        blockchainService.agregarRegistro(datos);
        return "redirect:/";
    }

    /**
     * Verifica la integridad de la cadena y retorna un reporte detallado.
     * @param model modelo de datos para reflejar el reporte en la vista.
     * @return el nombre de la plantilla inicial.
     */
    @GetMapping("/verificar")
    public String verificar(Model model) {
        org.cardona.cripto.dto.BlockchainReport reporte = blockchainService.verificarIntegridadDetallada();
        model.addAttribute("reporte", reporte);
        model.addAttribute("registros", blockchainService.obtenerTodos());
        return "index";
    }

    /**
     * Simula la alteración de un registro existente para comprobar que la verificación funciona.
     * @param model modelo de datos de Spring MVC.
     * @return el nombre de la plantilla inicial.
     */
    @GetMapping("/simular-alteracion")
    public String simularAlteracion(Model model) {
        Registro alterado = blockchainService.simularAlteracion();
        String mensaje = alterado == null
            ? "No hay registros para alterar"
            : "Registro alterado: ID " + alterado.getId();
        model.addAttribute("mensaje", mensaje);
        model.addAttribute("registros", blockchainService.obtenerTodos());
        return "index";
    }

    /**
     * Limpia la base de datos de todos los registros y reinicia la cadena de bloques.
     * @return redirección a la ruta raíz.
     */
    @GetMapping("/limpiar")
    public String limpiar() {
        blockchainService.limpiarRegistros();
        return "redirect:/";
    }
}

