package com.dongaston.bean;

import javax.annotation.PostConstruct;
import javax.enterprise.context.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.inject.Named;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

@Named("idiomaBean")
@SessionScoped
public class IdiomaBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private String idioma = "es";
    private Locale locale = new Locale("es");
    private Map<String, String> idiomasDisponibles;

    @PostConstruct
    public void init() {
        idiomasDisponibles = new LinkedHashMap<>();
        idiomasDisponibles.put("Español (ES)", "es");
        idiomasDisponibles.put("English (EN)", "en");
        idiomasDisponibles.put("Português (PT)", "pt");
        idiomasDisponibles.put("Français (FR)", "fr");
        aplicarLocale();
    }

    public void onIdiomaChange(ValueChangeEvent event) {
        if (event != null && event.getNewValue() != null) {
            this.idioma = event.getNewValue().toString();
        }
        aplicarLocale();
    }

    public void cambiarIdioma() {
        aplicarLocale();
    }

    private void aplicarLocale() {
        if (idioma == null || idioma.trim().isEmpty()) {
            idioma = "es";
        }
        this.locale = new Locale(idioma);
        FacesContext context = FacesContext.getCurrentInstance();
        if (context != null && context.getViewRoot() != null) {
            context.getViewRoot().setLocale(this.locale);
        }
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Locale getLocale() {
        return locale;
    }

    public Map<String, String> getIdiomasDisponibles() {
        return idiomasDisponibles;
    }
}