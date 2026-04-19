package prat.dam.prat.dam.C2526._6.acd.p04.web.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VisitaService {

    @Autowired
    private VisitaRepository repository;

    public List<VisitaMedica> findAll() {
        return repository.findAll();
    }

    public VisitaMedica findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public VisitaMedica save(VisitaMedica visita) {
        return repository.save(visita);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}