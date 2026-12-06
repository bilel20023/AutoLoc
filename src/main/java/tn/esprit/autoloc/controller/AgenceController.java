
package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgenceService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/agences")
@Tag(name = "Gestion des agences",
        description = "API de gestion des agences de location")
public class AgenceController {

    private final IAgenceService agenceService;

    @Operation(summary = "Afficher toutes les agences",
            description = "Récupérer la liste de toutes les agences")
    @GetMapping("/afficherToutesAgence")
    public List<Agence> getAllAgences() {
        return agenceService.afficherToutesAgences();
    }

    @Operation(summary = "Afficher une agence par ID",
            description = "Rechercher une agence par son identifiant")
    @GetMapping("/afficherAgenceById/{idAgence}")
    public Agence getAgenceById(@PathVariable Long idAgence) {
        return agenceService.afficherAgenceById(idAgence);
    }

    @Operation(summary = "Ajouter une agence",
            description = "Créer une nouvelle agence")
    @PostMapping
    public Agence ajouterAgence(@RequestBody Agence agence) {
        return agenceService.ajouterAgence(agence);
    }

    @Operation(summary = "Modifier une agence",
            description = "Mettre à jour les informations d'une agence")
    @PutMapping("/{modifierAgence}")
    public Agence modifierAgence(@RequestBody Agence agence) {
        return agenceService.modifierAgence(agence);
    }

    @Operation(summary = "Supprimer une agence",
            description = "Supprimer une agence par son identifiant")
    @DeleteMapping("/supprimerAgence/{idAgence}")
    public void deleteAgence(@PathVariable Long idAgence) {
        agenceService.supprimerAgence(idAgence);
    }
}
