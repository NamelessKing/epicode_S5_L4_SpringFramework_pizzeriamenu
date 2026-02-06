package it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity // Mappa la classe a una tabella del DB
@Table(name = "menu") // Nome tabella
public class Menu {

    @Id // Chiave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment del DB
    private Long id;

    @Column(nullable = false)
    private String nome;

    @OneToMany(mappedBy = "menu", cascade = CascadeType.ALL)
    // Un menu ha molte pizze, la FK sta in Pizza (campo "menu")
    private List<Pizza> pizze = new ArrayList<>();

    public Menu() {
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public List<Pizza> getPizze() {
        return pizze;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPizze(List<Pizza> pizze) {
        this.pizze = pizze;
    }

    public void addPizza(Pizza pizza) {
        // Mantiene coerente la relazione bidirezionale
        this.pizze.add(pizza);
        pizza.setMenu(this);
    }
}
