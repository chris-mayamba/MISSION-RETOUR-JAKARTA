package com.jakartaudbl.jakartamissions.beans;

import jakarta.faces.view.ViewScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.ejb.EJB;
import com.jakartaudbl.jakartamissions.business.UtilisateurEntrepriseBean;
import com.jakartaudbl.jakartamissions.entities.Utilisateur;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.io.Serializable;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author User
 */
@Named("utilisateurBean")
@ViewScoped
public class UtilisateurBean implements Serializable {
    private String username;
    private String email;
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{6,}$",
            message = "Le mot de passe doit contenir au moins une majuscule, un chiffre et un caractère spécial"
    )
    private String password;
    @NotBlank(message = "Veuillez confirmer votre mot de passe")
    private String confirmPassword;
    private String description;
    
    // Champs pour la modification du profil
    private String editPassword;
    private String editConfirmPassword;

    @EJB
    private UtilisateurEntrepriseBean utilisateurEntrepriseBean;
    
    public String getConfirmPassword() { return confirmPassword;}
    public void setConfirmPassword(String confirmPassword) {this.confirmPassword = confirmPassword;}
    
    public String getEditPassword() { return editPassword; }
    public void setEditPassword(String editPassword) { this.editPassword = editPassword; }
    
    public String getEditConfirmPassword() { return editConfirmPassword; }
    public void setEditConfirmPassword(String editConfirmPassword) { this.editConfirmPassword = editConfirmPassword; }

    public void chargerProfil() {
        FacesContext context = FacesContext.getCurrentInstance();
        String userEmail = (String) context.getExternalContext().getSessionMap().get("user");
        if (userEmail != null) {
            Utilisateur u = utilisateurEntrepriseBean.trouverUtilisateurParEmail(userEmail);
            if (u != null) {
                this.username = u.getUsername();
                this.email = u.getEmail();
                this.description = u.getDescription();
            }
        }
    }

    public void modifierProfil() {
        FacesContext context = FacesContext.getCurrentInstance();
        String userEmail = (String) context.getExternalContext().getSessionMap().get("user");

        if (userEmail != null) {
            Utilisateur u = utilisateurEntrepriseBean.trouverUtilisateurParEmail(userEmail);
            if (u != null) {
                u.setDescription(this.description);

                if (this.editPassword != null && !this.editPassword.isEmpty()) {
                    if (!this.editPassword.equals(this.editConfirmPassword)) {
                        context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Les mots de passe ne correspondent pas", null));
                        return;
                    }
                    // Validation du mot de passe
                    if (!this.editPassword.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{6,}$")) {
                         context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Le mot de passe doit contenir au moins une majuscule, un chiffre et un caractère spécial", null));
                         return;
                    }
                    
                    String hashedPassword = BCrypt.hashpw(this.editPassword, BCrypt.gensalt());
                    u.setPassword(hashedPassword);
                }

                utilisateurEntrepriseBean.modifierUtilisateur(u);
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Profil mis à jour avec succès", null));
                
                // Réinitialiser les champs de mot de passe
                this.editPassword = "";
                this.editConfirmPassword = "";
            }
        }
    }

    public String deconnexion() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/index.xhtml?faces-redirect=true";
    }

    public void ajouterUtilisateur() {
        FacesContext context = FacesContext.getCurrentInstance();
        // Vérifier si les mots de passe correspondent
        if (!password.equals(confirmPassword)) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Les mots de passe ne correspondent pas", null));
            return;
        }
        try {
            utilisateurEntrepriseBean.ajouterUtilisateurEntreprise(username, email, password, description);
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Utilisateur ajouté avec succès", null));
            System.out.println("Utilisateur ajouté : " + username + " - " + email);
            // Réinitialisation des champs
            username = "";
            email = "";
            password = "";
            confirmPassword = "";
            description = "";
        } catch (IllegalArgumentException iae) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ce nom d'utilisateur et cette adresse existent déjà.", null));
        } catch (Exception e) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Erreur lors de l'ajout : Ce nom d'utilisateur et/ou cette adresse existent déjà. " + e.getMessage(), null));
            e.printStackTrace();
        }
    }
    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}
    public String getDescription() {return description; }
    public void setDescription(String description) {this.description = description;}
    public void ajouteUtilisateur() {System.out.println("Utilisateur " + username + " ajouté");}
}