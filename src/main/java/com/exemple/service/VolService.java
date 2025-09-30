package com.exemple.service;

import com.exemple.dao.DemandeDAO;
import com.exemple.dao.DistanceDAO;
import com.exemple.model.Demande;
import com.exemple.model.Vol;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VolService {

    @Autowired
    private DistanceDAO distanceDAO;

    @Autowired
    private DemandeDAO demandeDAO;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public double calculerDuree(Vol vol, double vitesse) {
        if (vitesse <= 0) throw new IllegalArgumentException("Vitesse invalide");
        if (vol.getAd() == null || vol.getAa() == null) throw new IllegalArgumentException("Villes manquantes");

        double distance = distanceDAO.getDistance(vol.getAd(), vol.getAa());
        if (distance == -1) throw new IllegalArgumentException("Vol introuvable");

        double duree = distance / vitesse;

        int fkVol = jdbcTemplate.queryForObject(
            "SELECT id FROM vols WHERE ad = ? AND aa = ?",
            Integer.class,
            vol.getAd(), vol.getAa()
        );

        Demande demande = new Demande();
        demande.setDuree(duree);
        demande.setFkVol(fkVol);
        demandeDAO.save(demande);

        return duree;
    }
    //public List<Demande> getAllDemandes() {
    //    return demandeDAO.findAll();
   // }

}
