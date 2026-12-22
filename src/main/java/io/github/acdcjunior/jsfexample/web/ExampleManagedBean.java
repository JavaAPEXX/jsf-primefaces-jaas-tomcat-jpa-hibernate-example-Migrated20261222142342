package io.github.acdcjunior.jsfexample.web;

import jakarta.faces.bean.ManagedBean;
import jakarta.faces.bean.ViewScoped;

@ManagedBean
@ViewScoped
public class ExampleManagedBean {

    private int actionCounter = 0;

    private String exampleProperty = "Property Value";

    public String getExampleProperty() {
        return exampleProperty;
    }

    public void exampleAction() {
        this.exampleProperty += "######" + actionCounter++;
    }

}