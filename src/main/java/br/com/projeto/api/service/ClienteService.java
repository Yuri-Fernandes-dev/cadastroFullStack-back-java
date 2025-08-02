package br.com.projeto.api.service;


import br.com.projeto.api.model.Cliente;
import br.com.projeto.api.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;;


    public void cadastrar(Cliente cliente){

        clienteRepository.save(cliente);

    }

    public void editar(Cliente cliente){

        clienteRepository.save(cliente);

    }

   public void remover(long codigo){
        clienteRepository.deleteById(codigo);
   }

}
