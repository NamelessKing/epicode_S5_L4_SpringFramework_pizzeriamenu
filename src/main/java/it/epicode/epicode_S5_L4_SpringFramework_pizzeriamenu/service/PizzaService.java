package it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.service;

import it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities.Pizza;
import it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities.PizzaTopping;
import it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.repository.PizzaRepository;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service // Layer service: logica di business e transazioni
public class PizzaService {

    private final PizzaRepository pizzaRepository;

    public PizzaService(PizzaRepository pizzaRepository) {
        this.pizzaRepository = pizzaRepository;
    }

    @Transactional(readOnly = true)
    public int calcolaCalorieTotali(Long pizzaId) {
        // Carico pizza + toppings in una transazione per evitare LazyInitializationException
        Pizza pizza = pizzaRepository.findByIdWithToppings(pizzaId)
                .orElseThrow(() -> new IllegalArgumentException("Pizza non trovata: " + pizzaId));

        int totale = pizza.getCalorie();
        for (PizzaTopping link : pizza.getPizzaToppings()) {
            int calorieTopping = link.getTopping().getCalorie();
            int quantita = link.getQuantita();
            totale += calorieTopping * quantita;
        }

        return totale;
    }

    @Transactional(readOnly = true)
    public Optional<Pizza> findByIdWithToppings(Long pizzaId) {
        // Recupero pizza con toppings gia caricati (JOIN FETCH)
        return pizzaRepository.findByIdWithToppings(pizzaId);
    }
}
