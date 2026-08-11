package com.henrique.apiclientes.service;

import org.springframework.stereotype.Service;
import com.henrique.apiclientes.repository.ClienteRepository;
import com.henrique.apiclientes.model.ClienteModel;
import com.henrique.apiclientes.DTOrequest.ClienteRequestDTO;
import com.henrique.apiclientes.DTOresponse.ClienteResponseDTO;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.Optional;

@Service
@RequiredArgsConstructor


public class ClienteService {

    private final ClienteRepository clienteRepository;

    // CRIAR CLIENTE
    public ClienteResponseDTO cadastrarCliente(ClienteRequestDTO request) {
        ClienteModel cliente = new ClienteModel();
        cliente.setNome(request.getNome());
        cliente.setEmail(request.getEmail());
        cliente.setDataNascimento(request.getDataNascimento());
        cliente.setTelefone(request.getTelefone());
        cliente.setSexo(request.getSexo());
        cliente.setCpf(request.getCpf());

        ClienteModel clienteSalvo = clienteRepository.save(cliente);

        return new ClienteResponseDTO(
                clienteSalvo.getId(),
                clienteSalvo.getNome(),
                clienteSalvo.getEmail(),
                clienteSalvo.getDataNascimento(),
                clienteSalvo.getTelefone(),
                clienteSalvo.getSexo(),
                clienteSalvo.getCpf()
        );
    }

    // LISTAR TODOS OS CLIENTES
    public List<ClienteResponseDTO> listarClientes() {
        List<ClienteModel> clientesEncontrados = clienteRepository.findAll();
        List<ClienteResponseDTO> clientesResponse = new ArrayList<>();

        for (ClienteModel cliente : clientesEncontrados) {
            ClienteResponseDTO dto = new ClienteResponseDTO(
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getEmail(),
                    cliente.getDataNascimento(),
                    cliente.getTelefone(),
                    cliente.getSexo(),
                    cliente.getCpf()
            );
            clientesResponse.add(dto);
        }
        return clientesResponse;
    }

    // BUSCAR CLIENTE POR ID
    public Optional<ClienteResponseDTO> buscarPorId(Long id) {
        Optional<ClienteModel> clienteEncontrado = clienteRepository.findById(id);

        if (clienteEncontrado.isPresent()) {
            ClienteModel cliente = clienteEncontrado.get();
            ClienteResponseDTO dto = new ClienteResponseDTO(
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getEmail(),
                    cliente.getDataNascimento(),
                    cliente.getTelefone(),
                    cliente.getSexo(),
                    cliente.getCpf()
            );
            return Optional.of(dto);
        }

        return Optional.empty();
    }

    // BUSCAR CLIENTE POR CPF
    public Optional<ClienteResponseDTO> buscarPorCpf(String cpf) {
        Optional<ClienteModel> clienteEncontrado = clienteRepository.findByCpf(cpf);

        if (clienteEncontrado.isPresent()) {
            ClienteModel cliente = clienteEncontrado.get();
            ClienteResponseDTO dto = new ClienteResponseDTO(
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getEmail(),
                    cliente.getDataNascimento(),
                    cliente.getTelefone(),
                    cliente.getSexo(),
                    cliente.getCpf()
            );
            return Optional.of(dto);
        }

        return Optional.empty();
    }

    // BUSCAR CLIENTES POR NOME
    public List<ClienteResponseDTO> buscarPorNome(String nome) {
        List<ClienteModel> clientesEncontrados = clienteRepository.findByNomeContainingIgnoreCase(nome);
        List<ClienteResponseDTO> clientesResponse = new ArrayList<>();

        for (ClienteModel cliente : clientesEncontrados) {
            ClienteResponseDTO dto = new ClienteResponseDTO(
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getEmail(),
                    cliente.getDataNascimento(),
                    cliente.getTelefone(),
                    cliente.getSexo(),
                    cliente.getCpf()
            );
            clientesResponse.add(dto);
        }

        return clientesResponse;
    }

    // BUSCAR CLIENTES POR SEXO
    public List<ClienteResponseDTO> buscarPorSexo(String sexo) {
        List<ClienteModel> clientesEncontrados = clienteRepository.findBySexo(sexo);
        List<ClienteResponseDTO> clientesResponse = new ArrayList<>();

        for (ClienteModel cliente : clientesEncontrados) {
            ClienteResponseDTO dto = new ClienteResponseDTO(
                    cliente.getId(),
                    cliente.getNome(),
                    cliente.getEmail(),
                    cliente.getDataNascimento(),
                    cliente.getTelefone(),
                    cliente.getSexo(),
                    cliente.getCpf()
            );
            clientesResponse.add(dto);
        }

        return clientesResponse;
    }

    // ATUALIZAR CLIENTE
    public Optional<ClienteResponseDTO> atualizarCliente(Long id, ClienteRequestDTO request) {
        Optional<ClienteModel> clienteEncontrado = clienteRepository.findById(id);

        if (clienteEncontrado.isPresent()) {
            ClienteModel cliente = clienteEncontrado.get();
            cliente.setNome(request.getNome());
            cliente.setEmail(request.getEmail());
            cliente.setDataNascimento(request.getDataNascimento());
            cliente.setTelefone(request.getTelefone());
            cliente.setSexo(request.getSexo());
            cliente.setCpf(request.getCpf());

            ClienteModel clienteSalvo = clienteRepository.save(cliente);

            ClienteResponseDTO dto = new ClienteResponseDTO(
                    clienteSalvo.getId(),
                    clienteSalvo.getNome(),
                    clienteSalvo.getEmail(),
                    clienteSalvo.getDataNascimento(),
                    clienteSalvo.getTelefone(),
                    clienteSalvo.getSexo(),
                    clienteSalvo.getCpf()
            );
            return Optional.of(dto);
        }

        return Optional.empty();
    }

    // DELETAR CLIENTE
    public boolean deletarCliente(Long id) {
        Optional<ClienteModel> clienteEncontrado = clienteRepository.findById(id);

        if (clienteEncontrado.isPresent()) {
            clienteRepository.deleteById(id);
            return true;
        }

        return false;
    }
}


