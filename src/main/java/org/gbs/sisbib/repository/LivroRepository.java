package org.gbs.sisbib.repository;

import org.gbs.sisbib.domain.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    
}
