package tn.esprit.autoloc.autolocapi.service;

import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IClientRepository;
import tn.esprit.autoloc.autolocapi.web.dto.ClientResponseDTO;
import tn.esprit.autoloc.autolocapi.web.mapper.ClientMapper;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {

  private final IClientRepository clientRepository;
  private final ClientMapper clientMapper;

  @Override
  public Client create(Client client) {
    return clientRepository.save(client);
  }

  @Override
  public Client findById(Long id) {
    return clientRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Client", id));
  }

  @Override
  public List<Client> findAll() {
    return clientRepository.findAll();
  }

  @Override
  public Client update(Long id, Client client) {
    Client existant = findById(id);
    existant.setNom(client.getNom());
    existant.setPrenom(client.getPrenom());
    existant.setEmail(client.getEmail());
    existant.setTelephone(client.getTelephone());
    existant.setNumPermis(client.getNumPermis());
    existant.setDateInscription(client.getDateInscription());
    return clientRepository.save(existant);
  }

  @Override
  public void deleteById(Long id) {
    if (!clientRepository.existsById(id)) {
      throw new ResourceNotFoundException("Client", id);
    }
    clientRepository.deleteById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<ClientResponseDTO> getTop5ClientsByNombreReservations() {
    return clientRepository.findTopClientsByNombreReservations(PageRequest.of(0, 5))
        .stream()
        .map(clientMapper::toResponseDTO)
        .collect(Collectors.toList());
  }
}
