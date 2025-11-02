package pkMascotaSalvaje;

import pkMascotaSalvaje.pkHumano.Propietario;
import pkMascotaSalvaje.pkHumano.Veterinario;
import pkMascotaSalvaje.pkReinoViviente.pkAnimal.Cuy;
import pkMascotaSalvaje.pkReinoViviente.pkAnimal.Leon;
import pkMascotaSalvaje.pkReinoViviente.pkAnimal.Mamifero;

public class AppMascotaSalvaje {

    private String log;
    private String pass;
    
    public AppMascotaSalvaje(){
        setLog("userVet");
        setPass("passVet");
    }

    public void iniciarMundoAnimal() {
        Propietario propietario = new Propietario("123456789", "Juan", "Pérez");
        Veterinario veterinario = new Veterinario("159357426", "Ana", "Gómez");
        Leon leon = new Leon("Simba");
        Cuy cuy = new Cuy("Cuysillo");


        //desarrollar los casos de uso
        veterinario.setLogin("userVet");
        veterinario.setPassword("passVet");

       System.out.println("\n---caso de uso: REQ 02---");
        if (ingresar(veterinario)) {
            System.out.println("Acceso concedido " + veterinario.getNombre()+ ".");
            System.out.println("\n---caso de uso: REQ 01---");
            registrar(leon);
            registrar(cuy);

            //otros casos de uso...
            System.out.println("\n---caso de uso: REQ 04---");
            cuy.comer();
            leon.comer();   
            System.out.println(          leon.comer(cuy));
        }else{
            System.out.println("Acceso denegado");
        }

    }

    private  boolean ingresar(Veterinario usuario){
        return usuario.getLogin().equals(getLog()) && usuario.getPassword().equals(getPass());
    }
    private boolean registrar(Mamifero animal){
        System.out.println("Regisatar animal: "+animal.getNombre());
        return true;
    }



    public String getLog() {
        return log;
    }


    public void setLog(String log) {
        this.log = log;
    }


    public String getPass() {
        return pass;
    }


    public void setPass(String pass) {
        this.pass = pass;
    }

}
