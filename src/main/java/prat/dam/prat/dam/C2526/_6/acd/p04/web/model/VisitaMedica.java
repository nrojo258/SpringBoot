package prat.dam.prat.dam.C2526._6.acd.p04.web.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "VisitesMediques")
public class VisitaMedica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_Visita")
    private Long id;

    @Column(name = "Nom_Pacient", nullable = false, length = 40)
    private String pacient;

    @Column(name = "Nom_Metge", nullable = false, length = 40)
    private String metge;

    @Column(name = "Data", nullable = false)
    private LocalDate data;

    @Column(name = "Diagnostic", nullable = false, length = 250)
    private String diagnostic;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPacient() { return pacient; }
    public void setPacient(String pacient) { this.pacient = pacient; }
    public String getMetge() { return metge; }
    public void setMetge(String metge) { this.metge = metge; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public String getDiagnostic() { return diagnostic; }
    public void setDiagnostic(String diagnostic) { this.diagnostic = diagnostic; }
}