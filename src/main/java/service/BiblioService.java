package service;

import model.Livro;
import org.springframework.stereotype.Service;
import repository.BiblioRepository;

import java.util.List;

@Service
public class BiblioService {
    private List<model.Livro> livros;

    private final BiblioRepository repository;
    public BiblioService (BiblioRepository repository){
        this.repository = repository;
    }

    public List<Livro> listar(){
        return repository.findAll();
    }
    public Livro buscarPorId(Long id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Livro nao encontrado"));
    }

    public Livro atualizar(Long id, Livro novoLivro) {
        Livro livro = buscarPorId(id);
        livro.setTitulo(novoLivro.getTitulo());
        livro.setAutor(novoLivro.getAutor());
        return repository.save(livro);
    }

    public Livro salvar(Livro livro) {
        return repository.save(livro);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
