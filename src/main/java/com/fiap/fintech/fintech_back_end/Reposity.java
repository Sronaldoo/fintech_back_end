package com.fiap.fintech.fintech_back_end;

public class Reposity {clienteReposity.java;
    package com.fiap.fintech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.fiap.fintech.model.Cliente;

    public interface ClienteRepository extends JpaRepository<Cliente, Long> { }

}
