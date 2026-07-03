import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       Agenda agenda = new Agenda();
       Contacto migue = new Contacto("Miguel", "123", "miguel@email");
       Contacto andres = new Contacto("Andres", "123", "andres@email");
       Contacto daniel = new Contacto("Daniel", "123", "daniel@email");
       Contacto carol = new Contacto("Carol", "123", "carol@email");
       Contacto lina = new Contacto("Lina", "123", "lina@email");

       agenda.agregarContacto(migue);
       agenda.agregarContacto(daniel);
       agenda.agregarContacto(andres);
       agenda.agregarContacto(carol);
       agenda.agregarContacto(lina);
       agenda.agregarContacto(lina);
       agenda.buscarContacto("Peña");
       agenda.eliminarContacto("Lina");
       agenda.listarContactos();
       agenda.listarGrupos();
       agenda.agregarGrupo("Familia");
       agenda.agregarGrupo("Amigos");


       agenda.agregarContactoAGrupo("Carol", "Familia");
       agenda.agregarContactoAGrupo("Miguel", "Familia");
       agenda.agregarContactoAGrupo("Daniel", "Amigos");
       agenda.listarGrupos();
       agenda.mostrarContactosPorGrupo("Amigos");
       agenda.mostrarContactosPorGrupo("Familia");


    }
}