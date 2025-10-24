package controller;

import model.Livro;
import org.hibernate.mapping.List;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;
import org.springframework.web.bind.annotation.*;
import service.BiblioService;

@RestController
@RequestMapping("/livros")
@CrossOrigin(origins = "*")

public class BiblioController {

    private final BiblioService service;

    public BiblioController(BiblioService service){
        this.service = service;
    }

    @GetMapping
    public List<Livro> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public Livro buscar(@PathVariable Long id){
        return service.buscarPorId(id);
    }

    @PostMapping
    public Livro salvar(@RequestBody Livro livro){
        return service.salvar(livro);
    }

    @PutMapping("/{id}")
    public Livro atualizar(@PathVariable Long id, @RequestBody Livro livro){
        return service.atualizar(id, livro);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        service.deletar(id);
    }

}
