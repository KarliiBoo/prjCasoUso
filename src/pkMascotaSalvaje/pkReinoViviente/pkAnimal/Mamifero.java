package pkMascotaSalvaje.pkReinoViviente.pkAnimal;

public abstract class Mamifero extends AnimalVertebrado{
    public Mamifero(String nombre){
        super();
        setNombre(nombre);
        lactar();
    
    }

    public void lactar(){
        System.out.println("El mamífero está lactando....");
    }

    public void comer(){
        System.out.println("El mamífero esta comiendo....Hambre!!!");
    }

}
