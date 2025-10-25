package med.vol.api.direccion;

public record DatosDireccion(
        String calle,
        String distrito,
        String ciudad,
        String numero,
        String complemento) {
}
