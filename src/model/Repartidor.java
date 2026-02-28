package model;

public class Repartidor {
    private int id;
    private String nombre;

    //Constructor con ID
    public Repartidor(int id, String nombre){
        this.id=id; this.nombre=nombre;
    }

    //Constructor sin ID
    public Repartidor(String nombre){
        this.nombre=nombre;
    }

    //Getters y Setters
    public int getId(){ return id; }
    public void setId(int id){ this.id=id; }
    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre=nombre; }
}