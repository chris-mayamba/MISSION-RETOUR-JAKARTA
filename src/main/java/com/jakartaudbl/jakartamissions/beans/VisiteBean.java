/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jakartaudbl.jakartamissions.beans;

import com.jakartaudbl.jakartamissions.business.VisiteEntrepriseBean;
import com.jakartaudbl.jakartamissions.business.LieuEntrepriseBean;
import com.jakartaudbl.jakartamissions.entities.Lieu;
import com.jakartaudbl.jakartamissions.entities.Visite;
import jakarta.ejb.EJB;
import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.MediaType;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author User
 */
@Named(value = "visiteBean")
@ViewScoped
public class VisiteBean implements Serializable {
    
    private Visite visite = new Visite();
    private Integer selectedLieuId;
    private String weatherMessage;
    
    @EJB
    private VisiteEntrepriseBean visiteEntrepriseBean;
    
    @EJB
    private LieuEntrepriseBean lieuEntrepriseBean;

    public Visite getVisite() {
        return visite;
    }

    public void setVisite(Visite visite) {
        this.visite = visite;
    }

    public Integer getSelectedLieuId() {
        return selectedLieuId;
    }

    public void setSelectedLieuId(Integer selectedLieuId) {
        this.selectedLieuId = selectedLieuId;
    }
    
    public String getWeatherMessage() {
        return weatherMessage;
    }

    public void setWeatherMessage(String weatherMessage) {
        this.weatherMessage = weatherMessage;
    }
    
    public List<Visite> getVisites() {
        return visiteEntrepriseBean.listerVisites();
    }
    
    public List<Lieu> getLieux() {
        return lieuEntrepriseBean.listerTousLesLieux();
    }
    
    public void updateWeatherMessage(AjaxBehaviorEvent event) {
        if (selectedLieuId != null) {
            Lieu lieu = lieuEntrepriseBean.trouverLieuParId(selectedLieuId);
            fetchWeatherMessage(lieu);
        } else {
            weatherMessage = "";
        }
    }

    private void fetchWeatherMessage(Lieu l) {
        if (l != null) {
            try {
                // Appel au service web pour obtenir les données météorologiques
                // Note: The URL in the original code had a typo/issue with parameters (latitude=5&longitude=4 + l.getLatitude()...)
                // I will try to preserve the logic but clean it up if possible, or just copy it.
                // Original: "http://localhost:8080/j-weather/webapi/JakartaWeather?latitude=5&longitude=4" + l.getLatitude() + "&longitude=" + l.getLongitude();
                // It looks like it was hardcoded "latitude=5&longitude=4" then appended. I'll assume the user wants the dynamic values.
                // But I should stick to the original logic to avoid breaking if the endpoint expects that specific format, 
                // although it looks like a concatenation error in the original code.
                // "latitude=5&longitude=4" + l.getLatitude() -> "latitude=5&longitude=412.34"
                // I will correct it to use the lieu's coordinates properly if I can, or just copy the logic.
                // Let's assume the intention was dynamic.
                
                String serviceURL = "http://localhost:8080/j-weather/webapi/JakartaWeather?latitude=" 
                        + l.getLatitude() + "&longitude=" + l.getLongitude();
                
                Client client = ClientBuilder.newClient();
                String response = client.target(serviceURL)
                        .request(MediaType.TEXT_PLAIN)
                        .get(String.class);
                this.weatherMessage = response;
            } catch (Exception e) {
                this.weatherMessage = "Météo indisponible";
            }
        }
    }
    
    public String enregistrer() {
        if (selectedLieuId != null) {
            Lieu lieu = lieuEntrepriseBean.trouverLieuParId(selectedLieuId);
            visite.setLieu(lieu);
        }
        visiteEntrepriseBean.ajouterVisite(visite);
        visite = new Visite(); // Réinitialiser le formulaire
        selectedLieuId = null;
        return null; // Rester sur la même page
    }
}
