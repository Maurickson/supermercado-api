package br.com.supermercado.gerenciador.controller;

import br.com.supermercado.gerenciador.model.Produto;
import br.com.supermercado.gerenciador.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    private List<Produto> listarProdutos() {
        return produtoService.listaTodos();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Produto criarProduto (@RequestBody Produto produto){
        return produtoService.criarProduto(produto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizarProduto(@PathVariable Long id, @RequestBody Produto produtoDetalhes){
            Produto produtoAtualizado = produtoService.atualizaeProduto(id,produtoDetalhes);
            return ResponseEntity.ok(produtoAtualizado);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id){
            produtoService.deletarProduto(id);
            return ResponseEntity.noContent().build();
    }
}
