package practica01.demo.service;

import practica01.demo.domain.Arbol;
import practica01.demo.repository.ArbolRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ArbolServiceImpl implements ArbolService {

    @Autowired
    private ArbolRepository arbolRepository;

    @Override
    public List<Arbol> getArboles() {
        return arbolRepository.findAll();
    }

    @Override
    public Arbol getArbol(Arbol arbol) {
        return arbolRepository.findById(arbol.getIdArbol()).orElse(null);
    }

    @Override
    public void save(Arbol arbol) {
        arbolRepository.save(arbol);
    }

    @Override
    public void delete(Arbol arbol) {
        arbolRepository.deleteById(arbol.getIdArbol());
    }
}
