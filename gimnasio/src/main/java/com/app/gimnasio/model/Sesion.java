package com.app.gimnasio.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table (name = "sesiones")
public class Sesion {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;


    @Column (name = "fecha_hora", nullable = false)
    private String fechaHora;


    @Column (name = "plazas_maximas", nullable = false)
    private Integer plazasMaximas;


    @Column (name = "plazas_ocupadas", nullable = false)
    private Integer plazasOcupadas;


    @Column (nullable = false)
    private boolean cancelada;

    // IA
    // Esta anotacion sirve para que 2 socios no puedan acceder a una sesion al mismo tiempo (Como el synchronized de hilos) 
    // para que 2 accesos simultaneos no cuent como 1 solo
    @Version
    private long version;

    @ManyToOne
    @JoinColumn (name = "sala_id", nullable = false)
    private Sala sala;
    @ManyToOne
    @JoinColumn(name = "actividad_id", nullable = false)
    private Actividad actividad;

    @ManyToOne
    @JoinColumn (name = "monitor_id", nullable = false)
    private Monitor monitor;

    @OneToMany (mappedBy = "sesion")
    private List<ReservaClase> reservas;

    public Sesion() {
    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getFechaHora() {
        return fechaHora;
    }
    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }
    public Integer getPlazasMaximas() {
        return plazasMaximas;
    }
    public void setPlazasMaximas(Integer plazasMaximas) {
        this.plazasMaximas = plazasMaximas;
    }
    public Integer getPlazasOcupadas() {
        return plazasOcupadas;
    }
    public void setPlazasOcupadas(Integer plazasOcupadas) {
        this.plazasOcupadas = plazasOcupadas;
    }
    public boolean isCancelada() {
        return cancelada;
    }
    public void setCancelada(boolean cancelada) {
        this.cancelada = cancelada;
    }
    public long getVersion() {
        return version;
    }
    public void setVersion(long version) {
        this.version = version;
    }


   
}

