/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jakartaudbl.jakartamissions.business;

import com.jakartaudbl.jakartamissions.entities.Visite;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

/**
 *
 * @author User
 */
@Stateless
@LocalBean
public class VisiteEntrepriseBean {
    
    @PersistenceContext
    private EntityManager em;

    public void ajouterVisite(Visite visite) {
        em.persist(visite);
    }

    public List<Visite> listerVisites() {
        return em.createQuery("SELECT v FROM Visite v", Visite.class).getResultList();
    }
    
    public Visite trouverVisite(Long id) {
        return em.find(Visite.class, id);
    }
}
