package com.exemple.controller;

import com.exemple.model.Demande;
import com.exemple.model.Vol;
import com.exemple.service.VolService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/duree")
public class VolController {

    @Autowired
    private VolService volService;

    @PostMapping("/demande")
    public Vol calculerDuree(@RequestBody Vol vol) {
        double duree = volService.calculerDuree(vol, 800);
        vol.setDistance(duree);
        return vol;
    }
    
   // @GetMapping("/demandes") 
   // public List<Demande> getDemandes() {
    //    return volService.getAllDemandes();
   // }
}
