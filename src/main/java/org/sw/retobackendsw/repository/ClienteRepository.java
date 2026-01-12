package org.sw.retobackendsw.repository;

import org.sw.retobackendsw.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}