package task.models; //Ruta de la clase

//PROPIEDADES Y TRIBUTOS DE LA CLASE TASK
public class Task {  //clase task y atributos name, description, status
    private String name;
    private String description;
    private Boolean status;


    //CONSTRUCTORES

    //Constructor Vacio
    public Task(){}

    //constructor con parametros
    public Task(String name, String description, boolean status){  // Constructor con parametros
        this.name = name; // Asignación 
        this.description = description; // Asignación
        this.status = status; // Asignación
    } // El this hace referencia al contexto de la clase, en este caso los atributos y los metodos



    //SETTERS --> ASIGNAR, permite actualizar o establecer los datos de una variable

    public void setName(String name){  //Metodo publico para asignar el valor al atributo name
        this.name = name;
    }

    public void setDescription(String description){  //Metodo publico para asignar el valor al atributo description
        this.description = description;
    }

    public void setStatus( boolean status){  //Metodo publico para asignar el valor al atributo status
        this.status = status;
    }


    //GETTERS -->  OBTENER, métodos de acceso, devuelven el valor de un atributo

     public String getName(){  // metodo publico para obtener el valor del atributo name
        return this.name;  // retorna el valor del atributo name
     }

     public String getDescription(){
        return this.description;
     }

     public boolean getStatus(){
        return this.status;
     }

}
