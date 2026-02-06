package it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.runner;

import it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities.Menu;
import it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities.Pizza;
import it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities.Topping;
import it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.service.MenuService;
import it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.service.PizzaService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component // Esegue il codice all'avvio dell'app
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final PizzaService pizzaService;
    private final MenuService menuService;

    public DataInitializer(PizzaService pizzaService, MenuService menuService) {
        this.pizzaService = pizzaService;
        this.menuService = menuService;
    }

    @Override
    public void run(String... args) {
        // 1) Creo un menu base
        Menu menu = new Menu();
        menu.setNome("Menu Principale");

        // 2) Creo topping con calorie
        Topping mozzarella = new Topping();
        mozzarella.setNome("Mozzarella");
        mozzarella.setPrezzo(0.50);
        mozzarella.setCalorie(200);
        menu.addTopping(mozzarella);

        Topping prosciutto = new Topping();
        prosciutto.setNome("Prosciutto");
        prosciutto.setPrezzo(1.00);
        prosciutto.setCalorie(150);
        menu.addTopping(prosciutto);

        // 3) Creo una pizza base con calorie base
        Pizza margherita = new Pizza();
        margherita.setNome("Margherita");
        margherita.setPrezzo(6.50);
        margherita.setCalorie(700);
        menu.addPizza(margherita);

        // 4) Aggiungo topping con quantita (es. doppia mozzarella)
        margherita.addTopping(mozzarella, 2);
        margherita.addTopping(prosciutto, 1);

        // 5) Salvo il menu (salva anche pizze/topping grazie ai cascade PERSIST+MERGE)
        menuService.save(menu);

        // 6) Calcolo calorie totali usando il service (con JOIN FETCH)
        int totale = pizzaService.calcolaCalorieTotali(margherita.getId());
        log.info("Calorie totali Margherita: {}", totale);
    }
}
