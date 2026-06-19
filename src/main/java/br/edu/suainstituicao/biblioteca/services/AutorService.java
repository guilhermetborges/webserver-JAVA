package br.edu.suainstituicao.biblioteca.services;

import br.edu.suainstituicao.biblioteca.entities.Autor;
import br.edu.suainstituicao.biblioteca.repositories.AutorRepository;
import br.edu.suainstituicao.biblioteca.services.exceptions.DatabaseException;
import br.edu.suainstituicao.biblioteca.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    @Transactional(readOnly = true)
    public List<Autor> findAll() {
        return autorRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Autor findById(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Autor nao encontrado. Id: " + id));
    }

    @Transactional
    public Autor insert(Autor autor) {
        return autorRepository.save(autor);
    }

    @Transactional
    public Autor update(Long id, Autor autor) {
        try {
            Autor entity = autorRepository.getReferenceById(id);
            updateData(entity, autor);
            return autorRepository.save(entity);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Autor nao encontrado. Id: " + id);
        }
    }

    public void delete(Long id) {
        if (!autorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Autor nao encontrado. Id: " + id);
        }
        try {
            autorRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException("Nao e possivel excluir o autor pois existem registros relacionados");
        }
    }

    private void updateData(Autor entity, Autor autor) {
        entity.setNome(autor.getNome());
        entity.setNacionalidade(autor.getNacionalidade());
        entity.setDataNascimento(autor.getDataNascimento());
    }
}
