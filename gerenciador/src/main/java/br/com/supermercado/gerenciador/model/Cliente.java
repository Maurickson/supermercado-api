package br.com.supermercado.gerenciador.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true) // O email deve ser único
    private String email;

    // CascadeType.ALL significa que ao criar/deletar um cliente, o carrinho associado também será.
    // mappedBy indica que a entidade Carrinho é a dona do relacionamento.
    @OneToOne(mappedBy = "cliente", cascade = CascadeType.ALL)
    @JsonManagedReference
    private Carrinho carrinho;

}