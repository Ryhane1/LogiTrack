package com.logitrack.service;

import com.logitrack.entity.Client;
import com.logitrack.entity.Commande;
import com.logitrack.entity.LigneCommande;
import com.logitrack.entity.Produit;
import com.logitrack.enums.StatutCommande;
import com.logitrack.exception.ResourceNotFoundException;
import com.logitrack.repository.CommandeRepository;
import com.logitrack.repository.LigneCommandeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final LigneCommandeRepository ligneCommandeRepository;
    private final ClientService clientService;
    private final ProduitService produitService;

    /**
     * Crée une nouvelle commande pour un client existant.
     * Le body JSON doit contenir : { "clientId": 1 }
     */
    public Commande creerCommande(Long clientId) {
        Client client = clientService.getClientById(clientId);
        Commande commande = Commande.builder()
                .client(client)
                .statut(StatutCommande.EN_ATTENTE)
                .build();
        return commandeRepository.save(commande);
    }

    /**
     * Ajoute un produit (ligne de commande) à une commande existante.
     * Le body JSON doit contenir : { "produitId": 2, "quantite": 5 }
     */
    public LigneCommande ajouterProduitACommande(Long commandeId, Long produitId, Integer quantite) {
        Commande commande = getCommandeById(commandeId);
        Produit produit = produitService.getProduitById(produitId);

        LigneCommande ligne = LigneCommande.builder()
                .commande(commande)
                .produit(produit)
                .quantite(quantite)
                .build();

        return ligneCommandeRepository.save(ligne);
    }

    @Transactional(readOnly = true)
    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Commande getCommandeById(Long id) {
        return commandeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commande", id));
    }

    public Commande modifierStatut(Long id, StatutCommande nouveauStatut) {
        Commande commande = getCommandeById(id);
        commande.setStatut(nouveauStatut);
        return commandeRepository.save(commande);
    }

    // ── Derived Query ──────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<Commande> getCommandesByClient(Long clientId) {
        // Vérification que le client existe
        clientService.getClientById(clientId);
        return commandeRepository.findByClientId(clientId);
    }

    // ── @Query ─────────────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public long countCommandes() {
        return commandeRepository.countTotalCommandes();
    }

    @Transactional(readOnly = true)
    public Object getTopProduct() {
        return ligneCommandeRepository.findTopProduct()
                .orElseThrow(() -> new ResourceNotFoundException("Aucune commande enregistrée pour calculer le top produit."));
    }
}
