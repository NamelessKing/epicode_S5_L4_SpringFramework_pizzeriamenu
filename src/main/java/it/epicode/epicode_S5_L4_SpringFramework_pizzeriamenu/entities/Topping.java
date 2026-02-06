package it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities;

import jakarta.persistence.*;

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

    @Column(nullable = false) // Obbligatorio: un topping deve avere calorie
    private int calorie;

    @OneToMany(mappedBy = "topping", cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    // Relazione 1->N verso la tabella di join "pizza_toppings"
    // Con cascade PERSIST+MERGE salvo/aggiorno anche le righe di join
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

    public int getCalorie() {
        return calorie;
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

    public void setCalorie(int calorie) {
        this.calorie = calorie;
    }

    public void setPizzaToppings(List<PizzaTopping> pizzaToppings) {
        this.pizzaToppings = pizzaToppings;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }
}
