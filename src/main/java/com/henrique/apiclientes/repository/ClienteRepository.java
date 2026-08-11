package com.henrique.apiclientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.henrique.apiclientes.model.ClienteModel;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteModel, Long> {

    Optional<ClienteModel> findByCpf(String cpf);
    List<ClienteModel> findByNomeContainingIgnoreCase(String nome);
    List<ClienteModel> findBySexo(String sexo);

}
