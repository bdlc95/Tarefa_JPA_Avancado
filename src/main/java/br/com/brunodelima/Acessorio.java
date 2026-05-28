package br.com.brunodelima;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "acessorio")
public class Acessorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "descricao", nullable = false)
    private String descricao;

    // Muitos para muitos: um acessório pode estar em vários carros
    @ManyToMany(mappedBy = "acessorios")
    private List<Carro> carros;

    public Acessorio() {}

    public Acessorio(String descricao) {
        this.descricao = descricao;
    }

    public Long getId()            { return id; }
    public String getDescricao()   { return descricao; }
    public List<Carro> getCarros() { return carros; }

    @Override
    public String toString() {
        return "Acessorio{id=" + id + ", descricao='" + descricao + "'}";
    }
}