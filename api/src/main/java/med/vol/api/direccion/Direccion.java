package med.vol.api.direccion;

import jakarta.persistence.Embeddable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Direccion {

    @NotBlank
    private String calle;

    @NotBlank
    private String distrito;

    @NotBlank
    private String ciudad;

    @NotBlank
    private String numero;

    @NotBlank
    private String complemento;

    public Direccion(DatosDireccion direccion) {
        this.calle = direccion.calle();
        this.distrito = direccion.distrito();
        this.ciudad = direccion.ciudad();
        this.numero = direccion.numero();
        this.complemento = direccion.complemento();

    }

    public void actualizarDatos(@Valid DatosDireccion direccion) {
        if (direccion.calle() != null) this.calle = direccion.calle();
        if (direccion.distrito() != null) this.distrito = direccion.distrito();
        if (direccion.ciudad() != null) this.ciudad = direccion.ciudad();
        if (direccion.numero() != null) this.numero = direccion.numero();
        if (direccion.complemento() != null) this.complemento = direccion.complemento();
    }
}
