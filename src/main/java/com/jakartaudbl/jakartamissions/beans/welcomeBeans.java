/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jakartaudbl.jakartamissions.beans;

import com.jakartaudbl.jakartamissions.business.SessionManager;
import com.jakartaudbl.jakartamissions.entities.Utilisateur;
import com.jakartaudbl.jakartamissions.business.UtilisateurEntrepriseBean;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 *
 * @author User
 */
@RequestScoped
@Named("welcomeBean")

public class welcomeBeans {

    private String email;
    private String password;
    private String message;
    
    @Inject
    private SessionManager sessionManager;

    @Inject
    private UtilisateurEntrepriseBean utilisateurEntrepriseBean;

    public String sAuthentifier() {
        Utilisateur utilisateur = utilisateurEntrepriseBean.authentifier(email, password);
        FacesContext context = FacesContext.getCurrentInstance();
        if (utilisateur != null) {
            
            sessionManager.createSession("user", email);
            return "home?faces-redirect-true";
        } else {
            this.message = "Email ou mot de passe incorrecte.! ";
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, message, null));
            return null;
        }
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    /**
     *
     * private String nom; private String message; private String msgDeviseUsd;
     * // Résultat conversion IDR → USD private String msgDeviseIdr; // Résultat
     * conversion USD → IDR private float usd; private float idr; private final
     * DecimalFormat df = new DecimalFormat("#,###.##"); public float getUsd() {
     * return usd; } public void setUsd(float usd) { this.usd = usd; } public
     * float getIdr() { return idr; } public void setIdr(float idr) { this.idr =
     * idr; } public String getMsgDeviseUsd() { return msgDeviseUsd; } public
     * String getMsgDeviseIdr() { return msgDeviseIdr; } public void usdToIdr()
     * { this.idr = this.usd * 15500.0f; this.msgDeviseIdr =
     * df.format(this.idr); } public void idrToUsd(){ this.usd = this.idr /
     * 15500.0f; this.msgDeviseUsd = df.format(this.usd); } public String
     * getNom(){ return nom; } public void setNom(String nom){ this.nom = nom; }
     * public String getMessage(){ return message; } public void
     * setMessage(String message){ this.message = message; } public void
     * afficher(){ this.message = "Welcome to Indonesia dear " + this.nom;}
     *
     */
}
