import java.util.ArrayList;
import java.util.List;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Coleccion de objetos
		Alumnos alumno = new Alumnos("Raul pacheco", 53646441, 2311425471l, 'H');
		Alumnos alumno2 = new Alumnos("Rafael Bargas", 536363, 48484838383l, 'H');
		Alumnos alumno3 = new Alumnos("Mahili Flores", 646464, 67558585569l, 'M');
		
		//Declarar la lista
		List<Alumnos> lista = new ArrayList<Alumnos>();
		
		//Metodos del crud basico
		lista.add(alumno);
		lista.add(alumno2);
		lista.add(alumno3);
		
		//Mostrar la informacion de la lista
		System.out.println(lista);
		
		//Buscar elementos en la lista .get(indice)
		Alumnos alumnoEnco;
		
		alumnoEnco=lista.get(1);
		System.out.println("Se encontro el registro "+ alumnoEnco);
		
		//Editar ---primero hay que buscar
		alumnoEnco.setNombre("Fernando Octavio");
		
		//Mostrar
		System.out.println("Lista actualizado");
		System.out.println(lista);
		
		//Eliminar .remove()
		lista.remove(0);
		
		//Mostrar
		System.out.println(lista);
		

	}

}
