package practica01.demo.service;

import practica01.demo.domain.Arbol;
import java.util.List;

public interface ArbolService {
    List<Arbol> getArboles();
    Arbol getArbol(Arbol arbol);
    void save(Arbol arbol);
    void delete(Arbol arbol);
}
