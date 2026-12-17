package es.laboral.desin.centroSalud;

import java.util.List;

public class ServicioUsuarios {
	
	
	private static final List<Usuario> usuarios=List.of(new Usuario("admin","admin","Laura Méndez Ruiz","Administracion",true), new Usuario ("recepcion","recepcion", "Carlos Iglesias Pardo", "Recepcion",true));
	

	public static List<Usuario> getUsuarios() {
		return usuarios;
	}




	public static Usuario login(String usuario, String contrasenia) {
		
		for (Usuario u : usuarios) {
			
			if (u.getUsuario().equals(usuario) && u.getClave().equals(contrasenia)) {
				
				return u;
			}
			
			
		}
		
		return null;
		
	}
	
	
	
	
	

}
