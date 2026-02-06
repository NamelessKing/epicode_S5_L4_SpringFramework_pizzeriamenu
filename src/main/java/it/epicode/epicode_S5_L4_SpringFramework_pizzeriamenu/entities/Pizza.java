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
@Table(name = "pizze") // Nome esplicito della tabella: "pizze"
public class Pizza {

    @Id // Identifica la chiave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Il DB genera l'id (auto-increment)
    private Long id;

    @Column(nullable = false) // Obbligatorio: una pizza deve avere un nome
    private String nome;

    @Column(nullable = false) // Obbligatorio: una pizza deve avere un prezzo
    private double prezzo;

    @ManyToOne(optional = false) // Molte pizze appartengono a un solo menu
    @JoinColumn(name = "menu_id", nullable = false) // FK menu_id in "pizze"
    private Menu menu;

    @OneToMany(mappedBy = "pizza")
    // Relazione 1->N verso la tabella di join "pizza_toppings"
    // Ogni riga di join contiene: pizza + topping + quantita
    private List<PizzaTopping> pizzaToppings = new ArrayList<>();

    public Pizza() {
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

    public Menu getMenu() {
        return menu;
    }

    public List<PizzaTopping> getPizzaToppings() {
        return pizzaToppings;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    public void setPizzaToppings(List<PizzaTopping> pizzaToppings) {
        this.pizzaToppings = pizzaToppings;
    }

    public void addTopping(Topping topping, int quantita) {
        // Helper per creare una riga di join con quantita
        // 1) Creo il link PizzaTopping
        // 2) Aggiungo il link sia alla pizza che al topping
        PizzaTopping link = new PizzaTopping(this, topping, quantita);
        this.pizzaToppings.add(link);
        topping.getPizzaToppings().add(link);
    }
}
