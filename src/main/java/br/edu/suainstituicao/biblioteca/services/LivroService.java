package br.edu.suainstituicao.biblioteca.services;

import br.edu.suainstituicao.biblioteca.entities.Autor;
import br.edu.suainstituicao.biblioteca.entities.Livro;
import br.edu.suainstituicao.biblioteca.repositories.AutorRepository;
import br.edu.suainstituicao.biblioteca.repositories.LivroRepository;
import br.edu.suainstituicao.biblioteca.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Year;
import java.util.List;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public LivroService(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    @Transactional(readOnly = true)
    public List<Livro> findAll() {
        return livroRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Livro findById(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livro nao encontrado. Id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Livro> findByAutorId(Long autorId) {
        if (!autorRepository.existsById(autorId)) {
            throw new ResourceNotFoundException("Autor nao encontrado. Id: " + autorId);
        }
        return livroRepository.findByAutorId(autorId);
    }

    @Transactional
    public Livro insert(Livro livro) {
        validateBusinessRules(livro, null);
        Autor autor = getAutorById(livro.getAutor().getId());
        livro.setAutor(autor);
        return livroRepository.save(livro);
    }

    @Transactional
    public Livro update(Long id, Livro livro) {
        try {
            Livro entity = livroRepository.getReferenceById(id);
            validateBusinessRules(livro, id);
            Autor autor = getAutorById(livro.getAutor().getId());
            updateData(entity, livro, autor);
            return livroRepository.save(entity);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException("Livro nao encontrado. Id: " + id);
        }
    }

    public void delete(Long id) {
        if (!livroRepository.existsById(id)) {
            throw new ResourceNotFoundException("Livro nao encontrado. Id: " + id);
        }
        livroRepository.deleteById(id);
    }

    private void updateData(Livro entity, Livro livro, Autor autor) {
        entity.setTitulo(livro.getTitulo());
        entity.setIsbn(livro.getIsbn());
        entity.setAnoPublicacao(livro.getAnoPublicacao());
        entity.setNumeroPaginas(livro.getNumeroPaginas());
        entity.setAutor(autor);
    }

    private Autor getAutorById(Long autorId) {
        return autorRepository.findById(autorId)
                .orElseThrow(() -> new ResourceNotFoundException("Autor nao encontrado. Id: " + autorId));
    }

    private void validateBusinessRules(Livro livro, Long currentId) {
        if (livro.getAnoPublicacao() != null && livro.getAnoPublicacao() > Year.now().getValue()) {
            throw new ResponseStatusException(BAD_REQUEST, "O ano de publicacao nao pode ser maior que o ano atual");
        }

        boolean isbnExists = currentId == null
                ? livroRepository.existsByIsbn(livro.getIsbn())
                : livroRepository.existsByIsbnAndIdNot(livro.getIsbn(), currentId);

        if (isbnExists) {
            throw new ResponseStatusException(BAD_REQUEST, "Ja existe um livro cadastrado com este ISBN");
        }

        if (livro.getAutor() == null || livro.getAutor().getId() == null) {
            throw new ResponseStatusException(BAD_REQUEST, "O autor do livro deve ser informado pelo id");
        }
    }
}
