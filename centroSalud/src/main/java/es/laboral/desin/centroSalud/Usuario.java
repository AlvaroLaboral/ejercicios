package es.laboral.desin.centroSalud;

public class Usuario {
    private final String usuario;
    private final String clave;
    private final String nombre;
    private final String rol;
    private final boolean activo;
	public Usuario(String usuario, String clave, String nombre, String rol, boolean activo) {
		this.usuario = usuario;
		this.clave = clave;
		this.nombre = nombre;
		this.rol = rol;
		this.activo = activo;
	}
	
	
	public String getUsuario() {
		return usuario;
	}
	public String getClave() {
		return clave;
	}
	public String getNombre() {
		return nombre;
	}
	public String getRol() {
		return rol;
	}
	public boolean isActivo() {
		return activo;
	}
	
	
	public String getActivoTexto() {
	    return activo ? "Sí" : "No";
	}


	
}

