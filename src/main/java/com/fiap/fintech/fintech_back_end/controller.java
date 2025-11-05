package com.fiap.fintech.fintech_back_end;

public class controller {package com.fiap.fintech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.fiap.fintech.model.Cliente;
import com.fiap.fintech.service.ClienteService;

import java.util.List;

    @RestController
    @RequestMapping("/clientes")
    public class ClienteController {

        @Autowired
        private ClienteService service;

        @GetMapping
        public List<Cliente> listarTodos() {
            return service.listarTodos();
        }

        @GetMapping("/{id}")
        public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
            return service.buscarPorId(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }

        @PostMapping
        public Cliente salvar(@RequestBody Cliente cliente) {
            return service.salvar(cliente);
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deletar(@PathVariable Long id) {
            service.deletar(id);
            return ResponseEntity.noContent().build();
        }
    }

}
