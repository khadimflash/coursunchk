package sn.unchk.coursunchk.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import sn.unchk.coursunchk.dto.ClientResponse;
import sn.unchk.coursunchk.dto.CreateClientDTO;
import sn.unchk.coursunchk.services.ClientService;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService clientService;

    // POST http://localhost:8080/api/v1/clients
    @PostMapping
    public ResponseEntity<ClientResponse> create(@Valid @RequestBody CreateClientDTO dto) {
        ClientResponse created = clientService.create(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    // GET http://localhost:8080/api/v1/clients?page=0&size=20&sort=lastName,asc
    @GetMapping
    public PagedModel<ClientResponse> getAll(@PageableDefault(size = 20, sort = "id") Pageable pageable) {
        return new PagedModel<>(clientService.getAll(pageable));
    }

    // GET http://localhost:8080/api/v1/clients/{id}
    @GetMapping("/{id}")
    public ClientResponse getById(@PathVariable Long id) {
        return clientService.getById(id);
    }

    // PUT http://localhost:8080/api/v1/clients/{id}
    @PutMapping("/{id}")
    public ClientResponse update(@PathVariable Long id, @Valid @RequestBody CreateClientDTO dto) {
        return clientService.update(id, dto);
    }

    // DELETE http://localhost:8080/api/v1/clients/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        clientService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
