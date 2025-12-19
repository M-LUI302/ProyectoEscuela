
public class Alumnos {
	private String nombre;
	private long matricula;
	private long numCel;
	private char sexo;
	
	
	public Alumnos(String nombre, long matricula, long numCel, char sexo) {
		this.nombre = nombre;
		this.matricula = matricula;
		this.numCel = numCel;
		this.sexo = sexo;
	}


	@Override
	public String toString() {
		return "Alumnos [nombre=" + nombre + ", matricula=" + matricula + ", numCel=" + numCel + ", sexo=" + sexo + "]\n";
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public long getMatricula() {
		return matricula;
	}


	public void setMatricula(long matricula) {
		this.matricula = matricula;
	}


	public long getNumCel() {
		return numCel;
	}


	public void setNumCel(long numCel) {
		this.numCel = numCel;
	}


	public char getSexo() {
		return sexo;
	}


	public void setSexo(char sexo) {
		this.sexo = sexo;
	}
	
	
	
	
	
	

}
