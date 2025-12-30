/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jakartaudbl.jakartamissions.beans;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.IOException;

/**
 *
 * @author User
 */
@Named
@RequestScoped

public class NavigationBean {

    private void redirection(String destination) {
        try {
            FacesContext.getCurrentInstance().getExternalContext().redirect(destination);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void voirApropos() {
        try {
            FacesContext.getCurrentInstance().getExternalContext().redirect("pages/a_propos.xhtml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void voirLieu() {
        try {
            FacesContext.getCurrentInstance().getExternalContext().redirect("pages/lieu.xhtml");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void voirVisite() {
        this.redirection("pages/visite.xhtml");
    }
}
