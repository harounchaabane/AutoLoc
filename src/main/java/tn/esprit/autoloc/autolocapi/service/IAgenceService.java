package tn.esprit.autoloc.autolocapi.service;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceResponseDTO;
import tn.esprit.autoloc.autolocapi.web.dto.ChiffreAffairesAgenceDTO;

public interface IAgenceService {
  Agence create(Agence agence);
  Agence findById(Long id);
  List<Agence> findAll();
  Agence update(Long id, Agence agence);
  void deleteById(Long id);

  // Requêtes Keyword & JPQL
  List<AgenceResponseDTO> getAgencesWithContratMontantGreaterThan(BigDecimal montant);
  List<ChiffreAffairesAgenceDTO> getChiffreAffairesParAgence();
}
