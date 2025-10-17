package org.gbs.sisbib.controller;

import java.util.List;
import java.util.Optional;

import org.gbs.sisbib.domain.Livro;
import org.gbs.sisbib.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/livros")
public class LivroController {
    @Autowired
    private LivroRepository repository;

    @GetMapping // método get
    @ResponseStatus(HttpStatus.OK)
    public List<Livro> getLivros() {
        return this.repository.findAll(); // no sql seria select * from livro
    }

    @GetMapping("/{id}") // busca livro por id
    public ResponseEntity<Livro> getLivroById(@PathVariable Long id) {
        Optional<Livro> l = this.repository.findById(id);

        if (l.isPresent()) {
            return ResponseEntity.ok(l.get());
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping // método post p inserir um livro no bd
    @ResponseStatus(HttpStatus.CREATED) // codigo 201
    public Livro insertLivro(@RequestBody Livro livro) { 
        livro = this.repository.save(livro); // salva o livro no bd
        return livro;
    }

    @PutMapping("/{id}") // método put para atualizar um livro no bd
    public ResponseEntity<Livro> updateLivro(@PathVariable Long id, @Valid @RequestBody Livro livro) {
        if (!this.repository.existsById(id)) {
            return ResponseEntity.notFound().build();  // se não encontrar retorna not found
        }
        livro.setId(id);
        livro = this.repository.save(livro); // salva o livro atualizado no bd
        return ResponseEntity.ok(livro);
    }

    @DeleteMapping("/{id}") // método delete para excluir um livro no bd
    public ResponseEntity<Void> deleteLivro(@PathVariable Long id) {
        if (!this.repository.existsById(id)) {
            return ResponseEntity.notFound().build(); // se nao achar o id, retorna not found
        }
        this.repository.deleteById(id); 
        return ResponseEntity.noContent().build();
    }

}
