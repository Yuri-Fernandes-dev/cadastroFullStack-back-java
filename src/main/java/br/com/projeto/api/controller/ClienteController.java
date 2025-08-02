package br.com.projeto.api.controller;


import br.com.projeto.api.model.Cliente;
import br.com.projeto.api.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping
@RestController()
@CrossOrigin("*")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;


    @PostMapping("/cadastrar")
    public void cadastrarCliente(@RequestBody Cliente cliente){

        clienteService.cadastrar(cliente);

    }


    @PutMapping("/editar")
    public  void editarCliente(@RequestBody Cliente cliente){
        clienteService.editar(cliente);
    }

    @DeleteMapping("/{codigo}")
    public void removerCliente(@PathVariable long codigo){
        clienteService.remover(codigo);
    }
}
