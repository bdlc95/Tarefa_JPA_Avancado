package br.com.brunodelima;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "carro")
public class Carro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "modelo", nullable = false)
    private String modelo;

    @Column(name = "ano")
    private Integer ano;

    // Muitos para um: muitos carros pertencem a uma marca
    @ManyToOne
    @JoinColumn(name = "marca_id", nullable = false)
    private Marca marca;

    // Muitos para muitos: um carro tem vários acessórios
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "carro_acessorio",
            joinColumns = @JoinColumn(name = "carro_id"),
            inverseJoinColumns = @JoinColumn(name = "acessorio_id")
    )
    private List<Acessorio> acessorios;

    public Carro() {}

    public Carro(String modelo, Integer ano, Marca marca, List<Acessorio> acessorios) {
        this.modelo = modelo;
        this.ano = ano;
        this.marca = marca;
        this.acessorios = acessorios;
    }

    public Long getId()                  { return id; }
    public String getModelo()            { return modelo; }
    public Integer getAno()              { return ano; }
    public Marca getMarca()              { return marca; }
    public List<Acessorio> getAcessorios(){ return acessorios; }

    @Override
    public String toString() {
        return "Carro{id=" + id + ", modelo='" + modelo + "', ano=" + ano +
                ", marca=" + marca.getNome() + "}";
    }
}