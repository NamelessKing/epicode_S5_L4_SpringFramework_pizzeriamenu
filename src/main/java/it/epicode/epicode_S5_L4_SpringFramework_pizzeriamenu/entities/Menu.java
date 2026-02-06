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

@Entity // JPA: questa classe diventa una tabella nel database
@Table(name = "menu") // Nome esplicito della tabella: "menu"
public class Menu {

    @Id // Identifica la chiave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Il DB genera l'id (auto-increment)
    private Long id;

    @Column(nullable = false) // Obbligatorio: un menu deve avere un nome
    private String nome;

    @OneToMany(mappedBy = "menu", cascade = CascadeType.ALL)
    // Relazione 1->N: un menu contiene molte pizze
    // mappedBy="menu" significa: la FK e' nella tabella "pizze" (campo Pizza.menu)
    // cascade=ALL: se salvo/cancello un menu, le pizze collegate vengono salvate/cancellate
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
        // Helper per mantenere coerenti entrambi i lati della relazione
        // 1) aggiungo la pizza nella lista del menu
        // 2) setto il menu dentro la pizza (lato owner della relazione)
        this.pizze.add(pizza);
        pizza.setMenu(this);
    }
}
