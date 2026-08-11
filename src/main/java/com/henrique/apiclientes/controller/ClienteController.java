package com.henrique.apiclientes.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; //importa o CrossOrigin

import com.henrique.apiclientes.DTOresponse.ClienteResponseDTO;
import com.henrique.apiclientes.DTOrequest.ClienteRequestDTO;
import com.henrique.apiclientes.service.ClienteService;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*") //permite acesso de qualquer origem
@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor

public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping //Criar novo cliente
    public ResponseEntity<ClienteResponseDTO> cadastrarCliente(@RequestBody ClienteRequestDTO request) {
        ClienteResponseDTO clienteResponse = clienteService.cadastrarCliente(request);
        return ResponseEntity.ok(clienteResponse);
    }

    // GET /clientes
    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listarClientes() {
        List<ClienteResponseDTO> clientes = clienteService.listarClientes();
        return ResponseEntity.ok(clientes);
    }

    // GET /clientes/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> buscarPorId(@PathVariable Long id) {
        Optional<ClienteResponseDTO> clienteEncontrado = clienteService.buscarPorId(id);
        if (clienteEncontrado.isPresent()) {
            return ResponseEntity.ok(clienteEncontrado.get());
        }
        return ResponseEntity.notFound().build();
    }

    // GET /clientes/cpf/{cpf}
    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<ClienteResponseDTO> buscarPorCpf(@PathVariable String cpf) {
        Optional<ClienteResponseDTO> clienteEncontrado = clienteService.buscarPorCpf(cpf);
        if (clienteEncontrado.isPresent()) {
            return ResponseEntity.ok(clienteEncontrado.get());
        }
        return ResponseEntity.notFound().build();
    }

    // GET /clientes/nome/{nome}
    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<ClienteResponseDTO>> buscarPorNome(@PathVariable String nome) {
        List<ClienteResponseDTO> clientes = clienteService.buscarPorNome(nome);
        return ResponseEntity.ok(clientes);
    }

    // GET /clientes/sexo/{sexo}
    @GetMapping("/sexo/{sexo}")
    public ResponseEntity<List<ClienteResponseDTO>> buscarPorSexo(@PathVariable String sexo) {
        List<ClienteResponseDTO> clientes = clienteService.buscarPorSexo(sexo);
        return ResponseEntity.ok(clientes);
    }

    // PUT /clientes/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> atualizarCliente(@PathVariable Long id, @RequestBody ClienteRequestDTO request) {
        Optional<ClienteResponseDTO> clienteAtualizado = clienteService.atualizarCliente(id, request);
        if (clienteAtualizado.isPresent()) {
            return ResponseEntity.ok(clienteAtualizado.get());
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE /clientes/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCliente(@PathVariable Long id) {
        boolean deletado = clienteService.deletarCliente(id);
        if (deletado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}



