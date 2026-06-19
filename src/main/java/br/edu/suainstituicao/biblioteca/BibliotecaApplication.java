package br.edu.suainstituicao.biblioteca;

import br.edu.suainstituicao.biblioteca.entities.Autor;
import br.edu.suainstituicao.biblioteca.entities.Livro;
import br.edu.suainstituicao.biblioteca.repositories.AutorRepository;
import br.edu.suainstituicao.biblioteca.repositories.LivroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class BibliotecaApplication {

    public static void main(String[] args) {
        SpringApplication.run(BibliotecaApplication.class, args);
    }

    @Bean
    @Profile("dev")
    CommandLineRunner loadData(AutorRepository autorRepository, LivroRepository livroRepository) {
        return args -> {
            if (autorRepository.count() > 0 || livroRepository.count() > 0) {
                return;
            }

            Autor autor1 = new Autor();
            autor1.setNome("Machado de Assis");
            autor1.setNacionalidade("Brasileira");
            autor1.setDataNascimento(LocalDate.of(1839, 6, 21));

            Autor autor2 = new Autor();
            autor2.setNome("Clarice Lispector");
            autor2.setNacionalidade("Brasileira");
            autor2.setDataNascimento(LocalDate.of(1920, 12, 10));

            autorRepository.saveAll(List.of(autor1, autor2));

            Livro livro1 = new Livro();
            livro1.setTitulo("Dom Casmurro");
            livro1.setIsbn("9788535914849");
            livro1.setAnoPublicacao(1899);
            livro1.setNumeroPaginas(256);
            livro1.setAutor(autor1);

            Livro livro2 = new Livro();
            livro2.setTitulo("Memorias Postumas de Bras Cubas");
            livro2.setIsbn("9788535909555");
            livro2.setAnoPublicacao(1881);
            livro2.setNumeroPaginas(224);
            livro2.setAutor(autor1);

            Livro livro3 = new Livro();
            livro3.setTitulo("A Hora da Estrela");
            livro3.setIsbn("9788532509499");
            livro3.setAnoPublicacao(1977);
            livro3.setNumeroPaginas(96);
            livro3.setAutor(autor2);

            livroRepository.saveAll(List.of(livro1, livro2, livro3));
        };
    }
}
