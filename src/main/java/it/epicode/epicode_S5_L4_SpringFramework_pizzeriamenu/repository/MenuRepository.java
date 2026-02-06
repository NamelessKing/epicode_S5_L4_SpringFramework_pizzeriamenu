package it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.repository;

import it.epicode.epicode_S5_L4_SpringFramework_pizzeriamenu.entities.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Repository base per operazioni CRUD su Menu
public interface MenuRepository extends JpaRepository<Menu, Long> {
}
