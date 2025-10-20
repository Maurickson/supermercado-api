package br.com.supermercado.gerenciador.controller;

import br.com.supermercado.gerenciador.model.Carrinho;
import br.com.supermercado.gerenciador.service.CarrinhoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/carrinhos")
public class CarrinhoController {

    @Autowired
    private CarrinhoService carrinhoService;

    @GetMapping("/{id}")
    public ResponseEntity<Carrinho> buscarCarrinho(@PathVariable Long id) {
        return carrinhoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{carrinhoId}/produtos/{produtoId}")
    public ResponseEntity<Carrinho> adicionarProdutoAoCarrinho(@PathVariable Long carrinhoId, @PathVariable Long produtoId) {
            Carrinho carrinhoAtualizado = carrinhoService.adicionarProdutoAoCarrinho(carrinhoId,produtoId);
            return ResponseEntity.ok(carrinhoAtualizado);
    }

    @DeleteMapping("/{carrinhoId}/produto/{produtoId}")
    public ResponseEntity<Carrinho> removerProdutoDoCarrinho (@PathVariable Long carrinhoid, @PathVariable Long produtoId){
            Carrinho carrinhoAtualizado = carrinhoService.removerProdutoDoCarrinho(carrinhoid,produtoId);
            return ResponseEntity.ok(carrinhoAtualizado);
    }
}

