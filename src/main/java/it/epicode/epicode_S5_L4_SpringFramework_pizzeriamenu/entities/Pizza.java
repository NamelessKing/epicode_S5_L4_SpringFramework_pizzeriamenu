package it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity // Mappa la classe a una tabella del DB
@Table(name = "pizze") // Nome tabella
public class Pizza {

    @Id // Chiave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment del DB
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private double prezzo;

    @ManyToOne(optional = false) // Molte pizze possono appartenere a un solo menu
    @JoinColumn(name = "menu_id", nullable = false) // FK menu_id nella tabella pizze
    private Menu menu;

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

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }
}
