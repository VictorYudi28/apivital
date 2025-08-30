package br.com.fiap.apivital.services;

import br.com.fiap.apivital.entity.Fruta;
import br.com.fiap.apivital.repository.FrutaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;
import java.util.Optional;

@Service
public class FrutaService {
    @Autowired
    private FrutaRepository repository;

    public Fruta create(Fruta obj){
        return repository.save(obj);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

    public Fruta getId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fruta com ID " + id + " não encontrada!"));
    }

    public List<Fruta> getAll(){
        return repository.findAll();
    }

    public Fruta update(Fruta obj){
        Optional<Fruta> newObj = repository.findById(obj.getId());
        updateFruta(newObj, obj);
        return repository.save(newObj.get());
    }

    private void updateFruta(Optional<Fruta> newObj, Fruta obj){
        newObj.get().setNome(obj.getNome());
    }

    @ResponseStatus(HttpStatus.NOT_FOUND)
    public class ResourceNotFoundException extends RuntimeException {
        public ResourceNotFoundException(String message) {
            super(message);
        }
    }

}
