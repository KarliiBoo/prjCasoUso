package pkMascotaSalvaje.pkReinoViviente.pkAnimal;

public class Leon extends Mamifero{

    public Leon(String nombre){
        super(nombre);
    }

    public String comer(Cuy cuysillo){
        return "El leon esta comiendo al cuy llamado " + cuysillo.getNombre();
    }

}
