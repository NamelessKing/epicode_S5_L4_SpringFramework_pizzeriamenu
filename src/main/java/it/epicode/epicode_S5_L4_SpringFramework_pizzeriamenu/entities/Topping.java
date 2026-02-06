package it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity // JPA: questa classe diventa una tabella nel database
@Table(name = "toppings") // Nome esplicito della tabella: "toppings"
public class Topping {

    @Id // Identifica la chiave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Il DB genera l'id (auto-increment)
    private Long id;

    @Column(nullable = false) // Obbligatorio: un topping deve avere un nome
    private String nome;

    @Column(nullable = false) // Obbligatorio: un topping deve avere un prezzo
    private double prezzo;

    @OneToMany(mappedBy = "topping")
    // Relazione 1->N verso la tabella di join "pizza_toppings"
    // Ogni riga collega questo topping a una pizza + quantita
    private List<PizzaTopping> pizzaToppings = new ArrayList<>();

    @ManyToOne(optional = false)
    @JoinColumn(name = "menu_id", nullable = false) // FK verso la tabella menu
    private Menu menu;

    public Topping() {
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public List<PizzaTopping> getPizzaToppings() {
        return pizzaToppings;
    }

    public Menu getMenu() {
        return menu;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    public void setPizzaToppings(List<PizzaTopping> pizzaToppings) {
        this.pizzaToppings = pizzaToppings;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }
}
