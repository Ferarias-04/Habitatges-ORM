package cat.dam.habitatges.model;

import java.time.Year;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
@Entity
@Table(name = "Habitatge")
public class Habitatge {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name = "referencia_cadastral", nullable = false, unique= true, length=20)
    private String referenciaCadastral;

    @Column(nullable= false, length=150)
    private String adreca;

    @Column(nullable=false, length=50)
    private String poblacio;

    private double superficie;

    private int habitacions;

    @Column(name = "any_construccio", nullable=false)
    private int anyConstruccio;

    @Transient
    private int antiguitat;

    @OneToOne
    @JoinColumn(name="id_certificat", unique=true)
    private CertificatEnergetic certificat;

    public Habitatge() {
    }

    public Habitatge(String referenciaCadastral, String adreca, String poblacio,
                     double superficie, int habitacions, int anyConstruccio) {
        this.referenciaCadastral = referenciaCadastral;
        this.adreca = adreca;
        this.poblacio = poblacio;
        this.superficie = superficie;
        this.habitacions = habitacions;
        this.anyConstruccio = anyConstruccio;
    }

    public void calcularAntiguitat() {
        this.antiguitat = Year.now().getValue() - anyConstruccio;
    }

    public Long getId() {
        return id;
    }

    public String getReferenciaCadastral() {
        return referenciaCadastral;
    }

    public void setReferenciaCadastral(String referenciaCadastral) {
        this.referenciaCadastral = referenciaCadastral;
    }

    public String getAdreca() {
        return adreca;
    }

    public void setAdreca(String adreca) {
        this.adreca = adreca;
    }

    public String getPoblacio() {
        return poblacio;
    }

    public void setPoblacio(String poblacio) {
        this.poblacio = poblacio;
    }

    public double getSuperficie() {
        return superficie;
    }

    public void setSuperficie(double superficie) {
        this.superficie = superficie;
    }

    public int getHabitacions() {
        return habitacions;
    }

    public void setHabitacions(int habitacions) {
        this.habitacions = habitacions;
    }

    public int getAnyConstruccio() {
        return anyConstruccio;
    }

    public void setAnyConstruccio(int anyConstruccio) {
        this.anyConstruccio = anyConstruccio;
    }

    public int getAntiguitat() {
        return antiguitat;
    }

    public CertificatEnergetic getCertificat() {
        return certificat;
    }

    public void setCertificat(CertificatEnergetic certificat) {
        this.certificat = certificat;
    }
}