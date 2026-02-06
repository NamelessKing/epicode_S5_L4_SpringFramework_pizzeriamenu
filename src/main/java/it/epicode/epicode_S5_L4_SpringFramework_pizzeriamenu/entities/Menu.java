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

    @OneToMany(mappedBy = "menu", cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    // Relazione 1->N: un menu contiene molte pizze
    // mappedBy="menu" significa: la FK e' nella tabella "pizze" (campo Pizza.menu)
    // cascade=PERSIST+MERGE: salva/aggiorna le pizze quando salvo/aggiorno il menu
    // Niente REMOVE: cancellare un menu NON cancella le pizze
    private List<Pizza> pizze = new ArrayList<>();

    @OneToMany(mappedBy = "menu", cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    // Relazione 1->N: un menu contiene molti drink
    // mappedBy="menu" significa: la FK e' nella tabella "drinks" (campo Drink.menu)
    // cascade=PERSIST+MERGE: salva/aggiorna i drink quando salvo/aggiorno il menu
    // Niente REMOVE: cancellare un menu NON cancella i drink
    private List<Drink> drinks = new ArrayList<>();

    @OneToMany(mappedBy = "menu", cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    // Relazione 1->N: un menu contiene molti topping
    // mappedBy="menu" significa: la FK e' nella tabella "toppings" (campo Topping.menu)
    // cascade=PERSIST+MERGE: salva/aggiorna i topping quando salvo/aggiorno il menu
    // Niente REMOVE: cancellare un menu NON cancella i topping
    private List<Topping> toppings = new ArrayList<>();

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

    public List<Drink> getDrinks() {
        return drinks;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPizze(List<Pizza> pizze) {
        this.pizze = pizze;
    }

    public void setDrinks(List<Drink> drinks) {
        this.drinks = drinks;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    public void addPizza(Pizza pizza) {
        // Helper per mantenere coerenti entrambi i lati della relazione
        // 1) aggiungo la pizza nella lista del menu
        // 2) setto il menu dentro la pizza (lato owner della relazione)
        this.pizze.add(pizza);
        pizza.setMenu(this);
    }

    public void addDrink(Drink drink) {
        // Helper per mantenere coerenti entrambi i lati della relazione
        // 1) aggiungo il drink nella lista del menu
        // 2) setto il menu dentro il drink (lato owner della relazione)
        this.drinks.add(drink);
        drink.setMenu(this);
    }

    public void addTopping(Topping topping) {
        // Helper per mantenere coerenti entrambi i lati della relazione
        // 1) aggiungo il topping nella lista del menu
        // 2) setto il menu dentro il topping (lato owner della relazione)
        this.toppings.add(topping);
        topping.setMenu(this);
    }
}
