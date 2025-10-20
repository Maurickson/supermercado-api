package br.com.supermercado.gerenciador.service;

import br.com.supermercado.gerenciador.exception.ResourceNotFoundException;
import br.com.supermercado.gerenciador.model.Produto;
import br.com.supermercado.gerenciador.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto criarProduto(Produto produto){
        return produtoRepository.save(produto);
    }

    public List<Produto> listaTodos(){
        return produtoRepository.findAll();
    }

    public Produto atualizaeProduto(Long id, Produto produtoDetalhado){
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Produto não encontrado com o id: " + id));

        produto.setNome(produtoDetalhado.getNome());
        produto.setPreco(produtoDetalhado.getPreco());
        produto.setEstoque(produtoDetalhado.getEstoque());

        return produtoRepository.save(produto);
    }

    public void deletarProduto(Long id){
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Produto não encontrado com o id: " + id));
        produtoRepository.delete(produto);
    }
}
