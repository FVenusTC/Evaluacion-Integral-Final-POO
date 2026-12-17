package modelo;

public class Cliente extends Registro {

    private String documento;
    private String telefono;
    private String correo;

    public Cliente(int id, String nombre, String documento,
                   String telefono, String correo) {
        super(id, nombre);
        setDocumento(documento);
        setTelefono(telefono);
        setCorreo(correo);
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        if (documento == null || documento.trim().isEmpty()) {
            throw new IllegalArgumentException("Documento vacío");
        }
        this.documento = documento.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("Teléfono vacío");
        }
        this.telefono = telefono.trim();
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null) {
            throw new IllegalArgumentException("Correo inválido");
        }

        String limpio = correo.trim();
        int arroba = limpio.indexOf('@');

        if (arroba <= 0 || arroba != limpio.lastIndexOf('@')
                || arroba == limpio.length() - 1
                || limpio.contains(" ")) {
            throw new IllegalArgumentException("Correo inválido");
        }

        this.correo = limpio;
    }

    @Override
    public String mostrarResumen() {
        return "Cliente " + getId()
            + " - " + getNombre()
            + " | Documento: " + documento
            + " | Teléfono: " + telefono
            + " | Correo: " + correo;
    }
}