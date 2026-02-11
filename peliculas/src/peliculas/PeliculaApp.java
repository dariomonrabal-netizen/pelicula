package peliculas;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import peliculas.Pelicula.Genero;

public class PeliculaApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Pelicula> lista = new ArrayList<>();
		int opcion;
		int año;
		int duracion;
		do {
			System.out.println("0)Salir");
			System.out.println("1)Crear película");
			System.out.println("2)Mostrar todas las peliculas");
			System.out.println("3)Mostrar las películas de un género concreto");
			System.out.println("4)Buscar una película por título");
			System.out.println("5)Eliminar una película por título");
			System.out.println("6)Contar cuántas películas hay de cada género");
			System.out.println("7)Mostrar película más reciente");
			System.out.println("8)Mostrar pelicula en horas");
			opcion = sc.nextInt();
			sc.nextLine();

			switch (opcion) {
			case 1:
				System.out.println("Titulo: ");
				String titulo = sc.nextLine();
				System.out.println("Director: ");
				String director = sc.nextLine();
				while (true) {
					try {
						System.out.println("Año: ");
						año = sc.nextInt();
						System.out.println("Duracion en min: ");
						duracion = sc.nextInt();
						sc.nextLine();
						break;
					} catch (Exception e) {
						System.out.println("Solo números, intenta otra vez.");
						sc.nextLine();
					}
				}

				System.out.println("Elige el género (ACCION, COMEDIA, DRAMA, TERROR, CIENCIA_FICCION):");
				String genero = sc.nextLine();

				Pelicula p = new Pelicula(titulo, director, año, duracion, genero);
				lista.add(p);
				break;
			case 2:
				 if (lista.isEmpty()) {
				        System.out.println("No hay películas en la lista.");
				        break;
				    }
				for (Pelicula pelicula : lista) {
					System.out.println(pelicula.getTitulo());
				}
				break;
			case 3:
				 if (lista.isEmpty()) {
				        System.out.println("No hay películas en la lista.");
				        break;
				    }
				System.out.println("Género que buscas (ACCION, COMEDIA, DRAMA, TERROR, CIENCIA_FICCION): ");
				String generoBuscar = sc.nextLine();
				for (Pelicula pelicula : lista) {
					if (pelicula.getGenero().equals(generoBuscar)) {
						System.out.println(pelicula.getTitulo());
					}
				}
				break;
			case 4:
				if (lista.isEmpty()) {
					System.out.println("No hay películas en la lista.");
					break;
				}
				System.out.println("Pelicula que buscas");
				String peliculaBuscar = sc.nextLine();
				for (Pelicula pelicula : lista) {
					if (pelicula.getTitulo().equals(peliculaBuscar)) {
						System.out.println("Director: " + pelicula.getDirector());
						System.out.println("Año: " + pelicula.getAño());
						System.out.println("Duracion: " + pelicula.getDuracion());
						System.out.println("Genero: " + pelicula.getGenero());
					}
				}
				break;
			case 5:
				if (lista.isEmpty()) {
					System.out.println("No hay películas en la lista.");
					break;
				}
				System.out.println("Pelicula que eliminas");
				String peliculaEliminar = sc.nextLine();

				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).getTitulo().equals(peliculaEliminar)) {
						lista.remove(i);
						System.out.println("Película eliminada.");
						break;
					}
				}
				break;
			case 6:
				if (lista.isEmpty()) {
					System.out.println("No hay películas en la lista.");
					break;
				}
				int accion = 0;
				int comedia = 0;
				int drama = 0;
				int terror = 0;
				int cienciaFiccion = 0;

				for (Pelicula pelicula : lista) {
					String g = pelicula.getGenero();
					if (g.equals("ACCION")) {
						accion++;
					} else if (g.equals("COMEDIA")) {
						comedia++;
					} else if (g.equals("DRAMA")) {
						drama++;
					} else if (g.equals("TERROR")) {
						terror++;
					} else if (g.equals("CIENCIA_FICCION")) {
						cienciaFiccion++;
					}
				}

				System.out.println("Películas por género:");
				System.out.println("Acción: " + accion);
				System.out.println("Comedia: " + comedia);
				System.out.println("Drama: " + drama);
				System.out.println("Terror: " + terror);
				System.out.println("Ciencia Ficción: " + cienciaFiccion);
				break;
			case 7:

				if (lista.isEmpty()) {
					System.out.println("No hay películas en la lista.");
					break;
				}

				Pelicula masReciente = lista.get(0);

				for (Pelicula pelicula : lista) {
					if (pelicula.getAño() > masReciente.getAño()) {
						masReciente = pelicula;
					}
				}
				System.out.println("Película más reciente: " + masReciente.getTitulo());
//gh
				break;
			case 8:
				if (lista.isEmpty()) {
					System.out.println("No hay películas en la lista.");
					break;
				}

				for (Pelicula pelicula : lista) {
					double horas = pelicula.getDuracion() / 60.0;
					System.out.println(pelicula.getTitulo() + " dura " + horas + " horas.");
				}
				break;
			}
		} while (opcion != 0);
	}

}
