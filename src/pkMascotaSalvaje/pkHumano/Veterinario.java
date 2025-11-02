package pkMascotaSalvaje.pkHumano;

public class Veterinario extends Persona {
    private String login;
    private String password;

    public Veterinario(String nombre, String apellido) {
        super(nombre, apellido);
    }

    public Veterinario(String cedula, String nombre, String apellido) {
        super(cedula, nombre, apellido);
    }
    public boolean setClave(String login, String password) {
        if (this.login != null && this.password != null) {
            setLogin(login);
            setPassword(password);
            return true;
        }
        return false;
        
    }


    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
