package repository;

import model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BiblioRepository extends JpaRepository<Livro, Long> { }
