package com.springboot.clienteapp.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.springboot.clienteapp.models.entity.Cliente;
import com.springboot.clienteapp.models.entity.Ciudad;
import com.springboot.clienteapp.models.service.IClienteService;
import com.springboot.clienteapp.models.service.ICiudadService;
import com.springboot.clienteapp.util.LogConsole;

@Controller
@RequestMapping("/views/clientes")
public class ClienteController {

    @Autowired
    private IClienteService clienteService;

    @Autowired
    private ICiudadService ciudadService;

    @GetMapping("/")
    public String listarClientes(Model model) {

        List<Cliente> listadoClientes = clienteService.listarTodos();

        LogConsole.debug("Listando clientes (" + listadoClientes.size() + " encontrados)");

        model.addAttribute("titulo", "Lista de Clientes");
        model.addAttribute("clientes", listadoClientes);

        return "/views/clientes/listar";
    }

    @GetMapping("/create")
    public String crear(Model model) {

        Cliente cliente = new Cliente();
        List<Ciudad> ciudades = ciudadService.listaCiudades();

        LogConsole.debug("Ingresó al formulario de creación de cliente");

        model.addAttribute("titulo", "Formulario: Nuevo Cliente");
        model.addAttribute("cliente", cliente);
        model.addAttribute("ciudades", ciudades);

        return "/views/clientes/frmCrear";
    }

    @PostMapping("/save")
    public String guardar(@Valid @ModelAttribute Cliente cliente,
                          BindingResult result,
                          Model model,
                          RedirectAttributes attribute) {

        List<Ciudad> ciudades = ciudadService.listaCiudades();

        if (result.hasErrors()) {

            LogConsole.debug("Errores al intentar guardar cliente");

            model.addAttribute("titulo", "Formulario: Nuevo Cliente");
            model.addAttribute("cliente", cliente);
            model.addAttribute("ciudades", ciudades);

            return "/views/clientes/frmCrear";
        }

        clienteService.guardar(cliente);

        LogConsole.debug("Cliente guardado: " + cliente.getNombre());

        attribute.addFlashAttribute("success", "Cliente guardado con éxito");

        return "redirect:/views/clientes/";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable("id") Long idCliente,
                         Model model,
                         RedirectAttributes attribute) {

        Cliente cliente = clienteService.buscarPorId(idCliente);

        if (cliente == null) {

            LogConsole.debug("Error al editar: cliente no encontrado ID=" + idCliente);

            attribute.addFlashAttribute("error", "ATENCIÓN: El ID del cliente no existe");
            return "redirect:/views/clientes/";
        }

        LogConsole.debug("Editando cliente ID=" + idCliente);

        List<Ciudad> ciudades = ciudadService.listaCiudades();

        model.addAttribute("titulo", "Formulario: Editar Cliente");
        model.addAttribute("cliente", cliente);
        model.addAttribute("ciudades", ciudades);

        return "/views/clientes/frmCrear";
    }

    @GetMapping("/delete/{id}")
    public String eliminar(@PathVariable("id") Long idCliente,
                           RedirectAttributes attribute) {

        Cliente cliente = clienteService.buscarPorId(idCliente);

        if (cliente == null) {
            LogConsole.debug("Error al eliminar: cliente no encontrado ID=" + idCliente);
            attribute.addFlashAttribute("error", "ATENCIÓN: El ID del cliente no existe");
            return "redirect:/views/clientes/";
        }

        clienteService.eliminar(idCliente);

        LogConsole.debug("Cliente eliminado ID=" + idCliente);

        attribute.addFlashAttribute("warning", "Registro eliminado con éxito");

        return "redirect:/views/clientes/";
    }
}
