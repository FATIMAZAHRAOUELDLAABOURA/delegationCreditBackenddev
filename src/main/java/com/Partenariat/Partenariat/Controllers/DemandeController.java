package com.Partenariat.Partenariat.Controllers;

import com.Partenariat.Partenariat.Dtos.EtatRegionWordDTO;
import com.Partenariat.Partenariat.Dtos.OpinionDTO;
import com.Partenariat.Partenariat.Dtos.RowDTO;
import com.Partenariat.Partenariat.Entities.Demande;
import com.Partenariat.Partenariat.Entities.enums.Decision;
import com.Partenariat.Partenariat.Entities.enums.EtatDemande;
import com.Partenariat.Partenariat.Services.DemandeService;
import com.Partenariat.Partenariat.Services.OpinionService;
import com.Partenariat.Partenariat.Services.WordService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/demandes")
@CrossOrigin(origins = "http://localhost:4200") // 🔥 permet au frontend (Angular, React, etc.) d’appeler ton API
public class DemandeController {

    @Autowired
    DemandeService demandeService;
    @Autowired
    WordService wordService;
    @Autowired
    OpinionService opinionService;


    // ✅ Enregistrer une nouvelle demande
    @PostMapping
    public Demande enregistrerDemande(@RequestBody Demande demande) {
        return demandeService.creerDemande(demande);
    }

    // ✅ Obtenir une demande par ID
    @GetMapping("/id/{id}")
    public Demande getDemande(@PathVariable Long id) {
        return demandeService.getDemande(id);
    }

    // ✅ Obtenir toutes les demandes
    @GetMapping
    public List<Demande> getAllDemandes(HttpServletRequest request) {
        return demandeService.getAllDemandes(request);
    }

    @PutMapping("/central/{id}")
    public ResponseEntity<Demande> updateByCentral(
            @PathVariable Long id,
            @RequestBody Demande demande) {

        Demande updated = demandeService.updateByCentral(id, demande);
        return ResponseEntity.ok(updated);
    }

    // ✅ Mettre à jour une demande
    @PutMapping("/{id}")
    public Demande mettreAJourDemande(@PathVariable Long id, @RequestBody Demande demande) {
        return demandeService.mettreAJourDemande(id, demande);
    }

    // ✅ Supprimer une demande
    @DeleteMapping("/{id}")
    public void supprimerDemande(@PathVariable Long id) {
        demandeService.supprimerDemande(id);
    }

    @PutMapping("/valider/{id}")
    public ResponseEntity<String> validerDemande(@PathVariable Long id) {
        demandeService.validerDemande(id);
        return ResponseEntity.ok("Demande validée avec succès");
    }
    @PutMapping("/rejeter/{id}")
    public ResponseEntity<String> rejeterDemande(@PathVariable Long id) {
        demandeService.rejeterDemande(id);
        return ResponseEntity.ok("Demande Rejetée avec succès");
    }
    @PutMapping("/decision/{id}")
    public ResponseEntity<?> changerDecision(
            @PathVariable Long id,
            @RequestParam Decision decision) {

        demandeService.changerDecision(id, decision);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/suivi/{id}")
    public Demande saveSuivi(@PathVariable Long id, @RequestBody Demande d) {
        return demandeService.saveSuivi(id, d);
    }

    @PatchMapping("/etat/{id}")
    public Demande updateEtat(@PathVariable Long id, @RequestBody String nouvelEtat) {
        EtatDemande etat = EtatDemande.valueOf(nouvelEtat);
        return demandeService.updateEtat(id, etat);
    }
    @PutMapping("/updateSuiviEnvoye/{id}")
    public ResponseEntity<Demande> updateSuiviEnvoye(
            @PathVariable Long id,
            @RequestParam boolean envoye) {

        return ResponseEntity.ok(demandeService.updateSuiviEnvoye(id, envoye));
    }
    @GetMapping("/suivilist")
    public ResponseEntity<List<Demande>> getSuivisEnvoyes() {
        return ResponseEntity.ok(demandeService.getDemandesAvecSuiviEnvoye());
    }

    @GetMapping("/etat-region")
    public Map<String, Object> getEtat(
            @RequestParam String region,
            @RequestParam String annee
    ) {
        System.out.println(">>> Région reçue : [" + region + "]");
        System.out.println(">>> Année reçue : [" + annee + "]");
        return demandeService.getEtat(region, annee);
    }

    @GetMapping("/etat-region/word")
    public ResponseEntity<byte[]> generateWord(
            @RequestParam String region,
            @RequestParam String annee
    ) throws Exception {

        // 1️⃣ Récupérer les données métier
        Map<String, Object> etat = demandeService.getEtat(region, annee);

        // 2️⃣ Construire le DTO Word
        EtatRegionWordDTO dto = new EtatRegionWordDTO();
        dto.setNumero("31200"); // FIXE
        dto.setRegion(region);
        dto.setAnnee(annee);
        dto.setDate(LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMMM yyyy", new Locale("ar"))));

        dto.setInvestissements(
                (List<RowDTO>) etat.get("investissements")
        );
        dto.setFonctionnement(
                (List<RowDTO>) etat.get("fonctionnement")
        );

        // 3️⃣ Générer le Word
        byte[] file = wordService.generateWord(dto);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=etat_region.docx")
                .body(file);
    }

    @PostMapping("/{id}/opinions")
    public ResponseEntity<OpinionDTO> ajouterOpinion(
            @PathVariable Long id,
            @RequestBody OpinionDTO dto) {

        return ResponseEntity.ok(opinionService.ajouterOpinion(id, dto));
    }



    /* ✅ Exporter toutes les demandes + rubriques en Excel
    @GetMapping("/export")
    public ResponseEntity<byte[]> exportDemandes() throws IOException {
        ByteArrayInputStream in = excelExportService.exportDemandesToExcel();

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=demandes.xlsx");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(in.readAllBytes());
    }*/
}
