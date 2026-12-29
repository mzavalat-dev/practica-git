/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package holamundo;

/**
 *
 * @author LENOVO
 */
public class Estudiante {
    String nombre;
    String apellido;
    int cedula;
    String carrera;
    
//este es un gettere de nombre
    public String getNombre() {
        return nombre;
    }
//este es el setter del nombre aqui hice un control si el valor es vacio
    public void setNombre(String nombre) {
        if(nombre.isEmpty()){
            System.out.println("el nombre del objeto esta vacio");
        }else{
            this.nombre=nombre;
        }
        
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }
    
    public String getCarrera() {
        return carrera;
}

    public void setCarrera(String carrera) {
        this.carrera = carrera;
}
    
    Estudiante(){
    
    }
    Estudiante(String nombre,String apellido){
      this.nombre=nombre;
      this.apellido=apellido; 
    }
    
    Estudiante(String n, String a, int c){
         this.nombre=n;
         this.apellido=a;
         this.cedula=c;
    }
    
    public void imprimir(){
    System.out.println("El nombre:"+nombre+
            " su apellido:"+apellido+
            " su cedula:"+cedula+
            " su carrera:"+carrera);
    }
    
    public void imprimirCedula(){
        System.out.println("la cedula del estudiante es:"+cedula);
    }
    
}
