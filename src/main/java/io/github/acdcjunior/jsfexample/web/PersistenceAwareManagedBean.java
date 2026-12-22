package io.github.acdcjunior.jsfexample.web;

import io.github.acdcjunior.jsfexample.domain.Company;

import jakarta.faces.bean.ManagedBean;
import jakarta.faces.bean.ManagedProperty;
import jakarta.faces.bean.SessionScoped;
import jakarta.persistence.EntityManager;
import java.util.List;

@ManagedBean
@SessionScoped
public class PersistenceAwareManagedBean {

    @ManagedProperty("#{entityManagerFactoryBean.entityManager}")
    private EntityManager entityManager;

    public void setEntityManager(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public List<Company> getAllCompanies() {
        System.out.println("MY ENTITY MANAGER IS: "+entityManager);
        return entityManager.createQuery("select c FROM Company c").getResultList();
    }

}