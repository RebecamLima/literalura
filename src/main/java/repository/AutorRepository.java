package com.rebecamlima.literalura.repository;

import com.rebecamlima.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    // Busca um autor pelo nome exato para não duplicar no banco
    Optional<Autor> findByNomeIgnoreCase(String nome);
}