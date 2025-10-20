package br.com.supermercado.gerenciador.service;

import br.com.supermercado.gerenciador.exception.ResourceNotFoundException;
import br.com.supermercado.gerenciador.model.Carrinho;
import br.com.supermercado.gerenciador.model.Cliente;
import br.com.supermercado.gerenciador.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public Cliente criarCliente(Cliente cliente){
        Carrinho novoCarrinho = new Carrinho();
        cliente.setCarrinho(novoCarrinho);
        novoCarrinho.setCliente(cliente);

        return clienteRepository.save(cliente);
    }

    public  List<Cliente> listarTodos(){
        return clienteRepository.findAll();
    }

    public Cliente atualizarCliente(Long id, Cliente clienteDetalhes){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Cliente não encontrado com o id: " + id));

        cliente.setNome(clienteDetalhes.getNome());
        cliente.setEmail(clienteDetalhes.getEmail());

        return clienteRepository.save(cliente);
    }

    public void deletarCliente(Long id){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Cliente não encontrado com esse id: " + id));

        clienteRepository.delete(cliente);
    }
}
