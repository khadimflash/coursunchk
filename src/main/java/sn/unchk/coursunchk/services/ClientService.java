package sn.unchk.coursunchk.services;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.unchk.coursunchk.dto.ClientResponse;
import sn.unchk.coursunchk.dto.CreateClientDTO;
import sn.unchk.coursunchk.entity.Client;
import sn.unchk.coursunchk.exception.ConflictException;
import sn.unchk.coursunchk.exception.NotFoundException;
import sn.unchk.coursunchk.mapper.ClientMapper;
import sn.unchk.coursunchk.repository.ClientRepository;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ClientService {
    private final ClientRepository clientRepository;

    @Transactional
    public ClientResponse create(CreateClientDTO dto) {
        if (clientRepository.existsByEmail(dto.email())) {
            throw new ConflictException("Un client avec cet email existe déjà");
        }
        Client client = new Client();
        apply(client, dto);
        return ClientMapper.toResponse(clientRepository.save(client));
    }

    public Page<ClientResponse> getAll(Pageable pageable) {
        return clientRepository.findAll(pageable).map(ClientMapper::toResponse);
    }

    public ClientResponse getById(Long id) {
        return ClientMapper.toResponse(findEntity(id));
    }

    @Transactional
    public ClientResponse update(Long id, CreateClientDTO dto) {
        Client client = findEntity(id);
        if (clientRepository.existsByEmailAndIdNot(dto.email(), id)) {
            throw new ConflictException("Un autre client utilise déjà cet email");
        }
        apply(client, dto);
        return ClientMapper.toResponse(client);
    }

    @Transactional
    public void delete(Long id) {
        clientRepository.delete(findEntity(id));
        clientRepository.flush(); // force la vérification des contraintes (client ayant des commandes)
    }

    private Client findEntity(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Client introuvable : " + id));
    }

    private void apply(Client client, CreateClientDTO dto) {
        client.setFirstName(dto.firstName());
        client.setLastName(dto.lastName());
        client.setEmail(dto.email());
    }
}
