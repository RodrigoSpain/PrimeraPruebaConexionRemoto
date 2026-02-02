package Ejercicio;
import java.util.Scanner;
public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scn=new Scanner(System.in);
		
		System.out.print("Nombre: ");
		String nombre1=scn.nextLine();
		System.out.print("Apellidos(2): ");
		String apellidos2=scn.nextLine();
		System.out.print("Fecha de nacimiento: ");
		String fechaNacimiento=scn.nextLine();
		System.out.println("Asignaturas=> ");	
		String Asig1=scn.nextLine();
		String Asig2=scn.nextLine();
		String Asig3=scn.nextLine();
		String Asig4=scn.nextLine();
		String Asig5=scn.nextLine();
		
		System.out.println("Nombre: "+nombre1+", Apellidos: "+apellidos2+", Fecha de nacimiento: "+fechaNacimiento+", Curso: primero, Asignatura: "+Asig1+", Nota:9 " );
		System.out.println("Nombre: "+nombre1+", Apellidos: "+apellidos2+", Fecha de nacimiento: "+fechaNacimiento+", Curso: primero, Asignatura: "+Asig2+", Nota:5 ");
		System.out.println("Nombre: "+nombre1+", Apellidos: "+apellidos2+", Fecha de nacimiento: "+fechaNacimiento+", Curso: primero, Asignatura: "+Asig3+", Nota:6 ");
		System.out.println("Nombre: "+nombre1+", Apellidos: "+apellidos2+", Fecha de nacimiento: "+fechaNacimiento+", Curso: primero, Asignatura: "+Asig4+", Nota:8 ");
		System.out.println("Nombre: "+nombre1+", Apellidos: "+apellidos2+", Fecha de nacimiento: "+fechaNacimiento+", Curso: primero, Asignatura: "+Asig5+", Nota:10 ");




	}

}
