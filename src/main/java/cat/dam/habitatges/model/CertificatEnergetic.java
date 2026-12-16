package cat.dam.habitatges.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "certificats")
public class CertificatEnergetic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_registre", nullable = false, unique = true)
    private String numeroRegistre;

    @Column(nullable = false, length = 1)
    private String qualificacio;

    private double consum;

    private double emissions;

    @Column(name = "data_emissio", nullable = false)
    private LocalDate dataEmissio;

    @Column(name = "data_caducitat", nullable = false)
    private LocalDate dataCaducitat;

    public CertificatEnergetic() {
    }

    public CertificatEnergetic(String numeroRegistre, String qualificacio, double consum,
                               double emissions, LocalDate dataEmissio, LocalDate dataCaducitat) {
        this.numeroRegistre = numeroRegistre;
        this.qualificacio = qualificacio;
        this.consum = consum;
        this.emissions = emissions;
        this.dataEmissio = dataEmissio;
        this.dataCaducitat = dataCaducitat;
    }

    public Long getId() {
        return id;
    }

    public String getNumeroRegistre() {
        return numeroRegistre;
    }

    public void setNumeroRegistre(String numeroRegistre) {
        this.numeroRegistre = numeroRegistre;
    }

    public String getQualificacio() {
        return qualificacio;
    }

    public void setQualificacio(String qualificacio) {
        this.qualificacio = qualificacio;
    }

    public double getConsum() {
        return consum;
    }

    public void setConsum(double consum) {
        this.consum = consum;
    }

    public double getEmissions() {
        return emissions;
    }

    public void setEmissions(double emissions) {
        this.emissions = emissions;
    }

    public LocalDate getDataEmissio() {
        return dataEmissio;
    }

    public void setDataEmissio(LocalDate dataEmissio) {
        this.dataEmissio = dataEmissio;
    }

    public LocalDate getDataCaducitat() {
        return dataCaducitat;
    }

    public void setDataCaducitat(LocalDate dataCaducitat) {
        this.dataCaducitat = dataCaducitat;
    }

    @Override
    public String toString() {
        return "CertificatEnergetic{id=" + id + ", numeroRegistre='" + numeroRegistre
                + "', qualificacio='" + qualificacio + "'}";
    }
}