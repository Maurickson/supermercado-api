package br.com.supermercado.gerenciador.service;

import br.com.supermercado.gerenciador.exception.ResourceNotFoundException;
import br.com.supermercado.gerenciador.model.Carrinho;
import br.com.supermercado.gerenciador.model.Produto;
import br.com.supermercado.gerenciador.repository.ProdutoRepository;
import br.com.supermercado.gerenciador.repository.CarrinhoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CarrinhoService {

    @Autowired
    private CarrinhoRepository carrinhoRepository;

    @Autowired
    private ProdutoRepository  produtoRepository;

    public Optional<Carrinho> buscarPorId(Long id){
        return carrinhoRepository.findById(id);
    }

    public Carrinho adicionarProdutoAoCarrinho(Long carrinhoId, Long produtoId){
        Carrinho carrinho = carrinhoRepository.findById(carrinhoId)
                .orElseThrow(()-> new ResourceNotFoundException("Carrinho não encontrado!"));

        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(()-> new ResourceNotFoundException("Produto não encontrado!"));

        carrinho.getProdutos().add(produto);

        return carrinhoRepository.save(carrinho);
    }

    public Carrinho removerProdutoDoCarrinho(Long carrinhoid, Long produtoId){
        Carrinho carrinho = carrinhoRepository.findById(carrinhoid)
                .orElseThrow(()-> new ResourceNotFoundException("Carrinho não encontrado!"));
        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(()-> new ResourceNotFoundException("Produto não encontrado!"));
        carrinho.getProdutos().remove(produto);
        return carrinhoRepository.save(carrinho);
    }

}
