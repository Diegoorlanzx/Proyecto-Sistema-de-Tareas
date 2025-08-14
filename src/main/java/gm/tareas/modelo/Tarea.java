package gm.tareas.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tarea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idTarea;
    private String nombreTarea;
    private String responsable;
    private String estatus;

    public Tarea() {}

    public Tarea(Integer idTarea, String nombreTarea, String responsable, String estatus) {
        this.idTarea = idTarea;
        this.nombreTarea = nombreTarea;
        this.responsable = responsable;
        this.estatus = estatus;
    }

    public Integer getIdTarea() {
        return idTarea;
    }

    public String getNombreTarea() {
        return nombreTarea;
    }

    public String getResponsable() {
        return responsable;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setIdTarea(Integer idTarea) {
        this.idTarea = idTarea;
    }

    public void setNombreTarea(String nombreTarea) {
        this.nombreTarea = nombreTarea;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    @Override
    public String toString() {
        return "Tarea{" +
                "idTarea=" + idTarea +
                ", nombreTarea='" + nombreTarea + '\'' +
                ", responsable='" + responsable + '\'' +
                ", estatus='" + estatus + '\'' +
                '}';
    }
}
