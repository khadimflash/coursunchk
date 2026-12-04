package sn.unchk.coursunchk.mapper;

import sn.unchk.coursunchk.dto.ClientResponse;
import sn.unchk.coursunchk.entity.Client;

public final class ClientMapper {
    private ClientMapper() { }

    public static ClientResponse toResponse(Client client) {
        return new ClientResponse(client.getId(), client.getFirstName(), client.getLastName(), client.getEmail());
    }
}
