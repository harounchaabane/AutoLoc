package tn.esprit.autoloc.autolocapi.service;

import java.util.List;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.web.dto.ClientResponseDTO;

public interface IClientService {
  Client create(Client client);
  Client findById(Long id);
  List<Client> findAll();
  Client update(Long id, Client client);
  void deleteById(Long id);

  // Requête JPQL
  List<ClientResponseDTO> getTop5ClientsByNombreReservations();
}
