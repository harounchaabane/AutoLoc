package tn.esprit.autoloc.autolocapi.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceResponseDTO;
import tn.esprit.autoloc.autolocapi.web.dto.ChiffreAffairesAgenceDTO;
import tn.esprit.autoloc.autolocapi.web.mapper.AgenceMapper;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

  private final IAgenceRepository agenceRepository;
  private final AgenceMapper agenceMapper;

  @Override
  public Agence create(Agence agence) {
    return agenceRepository.save(agence);
  }

  @Override
  public Agence findById(Long id) {
    return agenceRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
  }

  @Override
  public List<Agence> findAll() {
    return agenceRepository.findAll();
  }

  @Override
  public Agence update(Long id, Agence agence) {
    Agence existant = findById(id);
    existant.setNom(agence.getNom());
    existant.setVille(agence.getVille());
    existant.setAdresse(agence.getAdresse());
    existant.setTelephone(agence.getTelephone());
    return agenceRepository.save(existant);
  }

  @Override
  public void deleteById(Long id) {
    if (!agenceRepository.existsById(id)) {
      throw new ResourceNotFoundException("Agence", id);
    }
    agenceRepository.deleteById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<AgenceResponseDTO> getAgencesWithContratMontantGreaterThan(BigDecimal montant) {
    if (montant == null) {
      throw new IllegalArgumentException("Le montant est obligatoire");
    }
    return agenceRepository.findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(montant)
        .stream()
        .map(agenceMapper::toResponseDTO)
        .collect(Collectors.toList());
  }

  @Override
  @Transactional(readOnly = true)
  public List<ChiffreAffairesAgenceDTO> getChiffreAffairesParAgence() {
    return agenceRepository.findChiffreAffairesParAgence()
        .stream()
        .map(row -> new ChiffreAffairesAgenceDTO(
            (Long) row[0],
            (String) row[1],
            (String) row[2],
            row[3] != null ? (BigDecimal) row[3] : BigDecimal.ZERO))
        .collect(Collectors.toList());
  }
}
