package it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities;

import jakarta.persistence.*;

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

    @Column(nullable = false) // Obbligatorio: una pizza deve avere calorie
    private int calorie;

    @ManyToOne(optional = false) // Molte pizze appartengono a un solo menu
    @JoinColumn(name = "menu_id", nullable = false) // FK menu_id in "pizze"
    private Menu menu;

    @OneToMany(mappedBy = "pizza", cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    // Relazione 1->N verso la tabella di join "pizza_toppings"
    // Con cascade PERSIST+MERGE salvo/aggiorno anche le righe di join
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

    public int getCalorie() {
        return calorie;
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

    public void setCalorie(int calorie) {
        this.calorie = calorie;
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
