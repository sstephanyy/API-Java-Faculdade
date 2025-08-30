package com.example.gerenciamento_tarefasAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.gerenciamento_tarefasAPI.model.Tarefa;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> { }