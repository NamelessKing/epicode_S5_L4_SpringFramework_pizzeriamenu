package it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity // Entita di join: rappresenta un topping applicato a una pizza
@Table(
        name = "pizza_toppings",
        uniqueConstraints = @UniqueConstraint(columnNames = {"pizza_id", "topping_id"})
)
public class PizzaTopping {

    @Id // Chiave primaria semplice (surrogate key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Il DB genera l'id (auto-increment)
    private Long id;

    @ManyToOne // Molte righe di join possono riferirsi alla stessa pizza
    @JoinColumn(name = "pizza_id", nullable = false) // FK verso la tabella pizze
    private Pizza pizza;

    @ManyToOne // Molte righe di join possono riferirsi allo stesso topping
    @JoinColumn(name = "topping_id", nullable = false) // FK verso la tabella toppings
    private Topping topping;

    @Column(nullable = false) // Quantita: permette "doppio topping" (es. 2, 3, ...)
    private int quantita;

    public PizzaTopping() {
    }

    public PizzaTopping(Pizza pizza, Topping topping, int quantita) {
        this.pizza = pizza;
        this.topping = topping;
        this.quantita = quantita;
    }

    public Long getId() {
        return id;
    }

    public Pizza getPizza() {
        return pizza;
    }

    public Topping getTopping() {
        return topping;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPizza(Pizza pizza) {
        this.pizza = pizza;
    }

    public void setTopping(Topping topping) {
        this.topping = topping;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }
}
