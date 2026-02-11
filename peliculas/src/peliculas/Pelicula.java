package peliculas;

public class Pelicula {
	enum Genero{ACCION, COMEDIA, DRAMA, TERROR, CIENCIA_FICCION};
	String titulo;
	String director;
	int año;
	int duracion;
	String genero;	

	public Pelicula(String titulo, String director, int año, int duracion, String genero) {
		super();
		this.titulo = titulo;
		this.director = director;
		this.año = año;
		this.duracion = duracion;
		this.genero = genero;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public Pelicula() {
		
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDirector() {
		return director;
	}

	public void setDirector(String director) {
		this.director = director;
	}

	public int getAño() {
		return año;
	}

	public void setAño(int año) {
		this.año = año;
	}

	public double getDuracion() {
		return duracion;
	}

	public void setDuracion(int duracion) {
		this.duracion = duracion;
	}
	
	
}
