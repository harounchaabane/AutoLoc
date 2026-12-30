package tn.esprit.autoloc.autolocapi.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autolocapi.domain.Client;

public interface IClientRepository extends JpaRepository<Client, Long> {
  Optional<Client> findByNomAndPrenom(String nom, String prenom);

  // Requête JPQL : top N clients par nombre de réservations
  @Query("SELECT c FROM Client c ORDER BY SIZE(c.reservations) DESC")
  List<Client> findTopClientsByNombreReservations(Pageable pageable);
}
