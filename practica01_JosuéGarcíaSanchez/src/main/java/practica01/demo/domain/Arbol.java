package practica01.demo.domain;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name="arbol")
public class Arbol implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_arbol")
    private Long idArbol;

    @Column(name="nombre_comun")
    private String nombreComun;

    @Column(name="tipo_flor")
    private String tipoFlor;

    @Column(name="dureza_madera")
    private Integer durezaMadera;

    @Column(name="altura_promedio")
    private Double alturaPromedio;

    @Column(name="ruta_imagen")
    private String rutaImagen;

    @Column(name="activo")
    private boolean activo;

    public Arbol() {}

    public Long getIdArbol() { return idArbol; }
    public void setIdArbol(Long idArbol) { this.idArbol = idArbol; }

    public String getNombreComun() { return nombreComun; }
    public void setNombreComun(String nombreComun) { this.nombreComun = nombreComun; }

    public String getTipoFlor() { return tipoFlor; }
    public void setTipoFlor(String tipoFlor) { this.tipoFlor = tipoFlor; }

    public Integer getDurezaMadera() { return durezaMadera; }
    public void setDurezaMadera(Integer durezaMadera) { this.durezaMadera = durezaMadera; }

    public Double getAlturaPromedio() { return alturaPromedio; }
    public void setAlturaPromedio(Double alturaPromedio) { this.alturaPromedio = alturaPromedio; }

    public String getRutaImagen() { return rutaImagen; }
    public void setRutaImagen(String rutaImagen) { this.rutaImagen = rutaImagen; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}
