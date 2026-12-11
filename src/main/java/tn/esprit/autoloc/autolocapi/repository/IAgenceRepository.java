package tn.esprit.autoloc.autolocapi.repository;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autolocapi.domain.Agence;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

  // Requête keyword : agences ayant au moins un contrat dont le montant total est supérieur au montant donné
  List<Agence> findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(BigDecimal montant);

  // Requête JPQL : chiffre d'affaires (somme des montants de contrats) par agence
  @Query("SELECT a.idAgence, a.nom, a.ville, SUM(c.montantTotal) "
      + "FROM Agence a "
      + "LEFT JOIN a.vehicules v "
      + "LEFT JOIN v.reservations r "
      + "LEFT JOIN r.contrat c "
      + "GROUP BY a.idAgence, a.nom, a.ville")
  List<Object[]> findChiffreAffairesParAgence();
}
