package com.fiap.fintech.fintech_back_end;

public class service {ClienteService.javapackage com.fiap.fintech.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fiap.fintech.model.Cliente;
import com.fiap.fintech.repository.ClienteRepository;

import java.util.List;
import java.util.Optional;

    @Service
    public class ClienteService {

        @Autowired
        private ClienteRepository repository;

        public List<Cliente> listarTodos() {
            return repository.findAll();
        }

        public Optional<Cliente> buscarPorId(Long id) {
            return repository.findById(id);
        }

        public Cliente salvar(Cliente cliente) {
            return repository.save(cliente);
        }

        public void deletar(Long id) {
            repository.deleteById(id);
        }
    }


}
