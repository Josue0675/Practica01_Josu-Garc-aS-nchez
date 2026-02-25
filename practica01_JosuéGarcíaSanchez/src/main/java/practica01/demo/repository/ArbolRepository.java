package practica01.demo.repository;

import practica01.demo.domain.Arbol;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArbolRepository extends JpaRepository<Arbol, Long> {
}
