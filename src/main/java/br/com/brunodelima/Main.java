package br.com.brunodelima;

import jakarta.persistence.*;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("tarefaJPAAvancadoPU");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        // Cria marca
        Marca marca = new Marca("Volkswagen", "Alemanha");
        em.persist(marca);

        // Cria acessórios
        Acessorio arCondicionado = new Acessorio("Ar Condicionado");
        Acessorio vidroEletrico  = new Acessorio("Vidro Elétrico");
        em.persist(arCondicionado);
        em.persist(vidroEletrico);

        // Cria carro com marca e acessórios
        Carro carro = new Carro("Gol", 2023, marca, List.of(arCondicionado, vidroEletrico));
        em.persist(carro);

        em.getTransaction().commit();

        // Busca e exibe
        Carro encontrado = em.find(Carro.class, carro.getId());
        System.out.println("Carro salvo: " + encontrado);
        System.out.println("Marca: " + encontrado.getMarca());
        System.out.println("Acessórios: " + encontrado.getAcessorios());

        em.close();
        emf.close();
    }
}