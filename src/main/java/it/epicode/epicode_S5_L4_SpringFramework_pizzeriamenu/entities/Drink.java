package it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity // JPA: questa classe diventa una tabella nel database
@Table(name = "drinks") // Nome esplicito della tabella: "drinks"
public class Drink {

    @Id // Identifica la chiave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Il DB genera l'id (auto-increment)
    private Long id;

    @Column(nullable = false) // Obbligatorio: il drink deve avere un nome
    private String nome;

    @Column(nullable = false) // Obbligatorio: il drink deve avere un prezzo
    private double prezzo;

    @Column(nullable = false) // Obbligatorio: il drink deve avere calorie
    private int calorie;

    // Campo opzionale (es. volume in cl)
    private double volume;

    @ManyToOne(optional = false) // Molti drink appartengono a un solo menu
    @JoinColumn(name = "menu_id", nullable = false) // FK verso la tabella menu
    private Menu menu;

    public Drink() {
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

    public double getVolume() {
        return volume;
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

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }
}
