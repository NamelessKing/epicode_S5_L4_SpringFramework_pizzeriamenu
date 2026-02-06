package it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.service;

import it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities.Menu;
import it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.repository.MenuRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service // Service: layer intermedio per logica e transazioni su Menu
public class MenuService {

    private final MenuRepository menuRepository;

    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    @Transactional // Salvataggio in transazione per garantire consistenza
    public Menu save(Menu menu) {
        return menuRepository.save(menu);
    }
}
