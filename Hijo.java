public class Hijo extends Papa {
    //atributos
protected String escuela;
protected String hobbies;


//constructor hijo
public Hijo (String nombre, int edad ,String trabajo, String escuela, String hobbies) {
//llamar al constructor del papa;
super(nombre,edad,trabajo);

//constructor hijo;
this.escuela=escuela;
this.hobbies=hobbies;
}

//polimorfismo
@Override
public void saludar(){
    
System.out.println("Hola soy el hijo");
System.out.println("Nombre"+this.nombre);
System.out.println("Edad "+this.edad);
System.out.println("Trabajo "+this.trabajo);
System.out.println("Escuela "+this.escuela);
System.out.println("Hobbies "+this.hobbies);

      }
   
}
