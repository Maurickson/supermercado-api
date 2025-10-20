package br.com.supermercado.gerenciador.repository;

import br.com.supermercado.gerenciador.model.Carrinho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarrinhoRepository extends JpaRepository<Carrinho,Long>{
}
