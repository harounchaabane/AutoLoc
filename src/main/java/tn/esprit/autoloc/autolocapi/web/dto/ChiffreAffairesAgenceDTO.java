package tn.esprit.autoloc.autolocapi.web.dto;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ChiffreAffairesAgenceDTO {
  private Long idAgence;
  private String nomAgence;
  private String ville;
  private BigDecimal chiffreAffaires;
}
