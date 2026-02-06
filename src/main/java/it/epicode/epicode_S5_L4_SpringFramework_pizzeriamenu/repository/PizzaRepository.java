package it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.repository;

import it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities.Pizza;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository // Repository Spring Data per l'accesso ai dati Pizza
public interface PizzaRepository extends JpaRepository<Pizza, Long> {

    @Query("""
            SELECT p
            FROM Pizza p
            LEFT JOIN FETCH p.pizzaToppings pt
            LEFT JOIN FETCH pt.topping t
            WHERE p.id = :id
            """)
    // Carica anche i toppings per evitare LazyInitializationException
    Optional<Pizza> findByIdWithToppings(@Param("id") Long id);
}
