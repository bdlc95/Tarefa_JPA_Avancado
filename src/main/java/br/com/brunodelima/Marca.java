package br.com.brunodelima;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "marca")
public class Marca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "pais_origem")
    private String paisOrigem;

    // Um para muitos: uma marca tem vários carros
    @OneToMany(mappedBy = "marca", cascade = CascadeType.ALL)
    private List<Carro> carros;

    public Marca() {}

    public Marca(String nome, String paisOrigem) {
        this.nome = nome;
        this.paisOrigem = paisOrigem;
    }

    public Long getId()           { return id; }
    public String getNome()       { return nome; }
    public String getPaisOrigem() { return paisOrigem; }
    public List<Carro> getCarros(){ return carros; }

    @Override
    public String toString() {
        return "Marca{id=" + id + ", nome='" + nome + "', paisOrigem='" + paisOrigem + "'}";
    }
}