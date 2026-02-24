public class Papa {
    //atributo 
    protected String nombre;
    protected int edad;
    protected String trabajo;



    //constrcutor
    public Papa(String nombre, int edad, String Trabajo){
    this.nombre= nombre;
    this.edad= edad;
    this.trabajo= trabajo; 

    }
    

    //metodo del papá
    public void saludar(){
        System.out.println("Hola soy el papá");
        System.out.println("Nombre "+this.nombre);
        System.out.println("Edad "+this.edad);
        System.out.println("Trabajo "+ this.trabajo);

    }
    
}
