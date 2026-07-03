import java.util.*;

public class Agenda {
    private Map<String, Contacto> almacenarContactos  = new HashMap<>();
    private Set<String> gruposContacto = new TreeSet<>();
    private List<Contacto> contactosInsertados = new ArrayList<>(); //Esto no lo usamos
    private Map<String, List<Contacto>> listaDeGrupos = new HashMap<>(); //Se crea un nuevo Map para almacenar una lista de contactos por cada grupo creado

    public void agregarContacto(Contacto c){
        if (!almacenarContactos.containsKey(c.getNombre())){
            almacenarContactos.put(c.getNombre(), c);
        }else{
            System.out.println("Ya existe un contacto con el nombre"+ c.getNombre());
        }
    }
    public void buscarContacto(String nombre){
        Contacto contacto = almacenarContactos.get(nombre);
        if(contacto!=null){
            System.out.println("El contacto buscado es: "+contacto.toString());
        }else {
            System.out.println("El contacto "+ nombre +" no fue encontrado");
        }
    }
    public void eliminarContacto(String nombre){
        Contacto contacto = almacenarContactos.get(nombre);
        if(contacto!=null){
            almacenarContactos.remove(nombre);
            System.out.println(nombre + " eliminado correctamente");
        }else {
            System.out.println("El contacto "+ nombre+" no fue encontrado");
        }
    }
    public void listarContactos(){
        Map<String, Contacto> listaOrdenada = new TreeMap<>();
        listaOrdenada.putAll(almacenarContactos);
        //System.out.println(listaOrdenada.toString());
        for (Map.Entry<String, Contacto> elemento : listaOrdenada.entrySet()) {
            System.out.println(elemento.toString());
        }
    }
    public void agregarGrupo(String nombreGrupo){
        if (!gruposContacto.contains(nombreGrupo)){
            this.gruposContacto.add(nombreGrupo);
            this.listaDeGrupos.put(nombreGrupo, new ArrayList<>()); // Agregamos la clave del grupo con su respectiva lista vacia
            System.out.println("Grupo "+nombreGrupo +" creado");
        }else{
            System.out.println("Grupo "+nombreGrupo+" ya existe");
        }
    }

    public void agregarContactoAGrupo(String nombreContacto, String nombreGrupo){
        //Validamos que el contacto que se quiera agregar a un grupo este registrado anteriormente
        if(!almacenarContactos.containsKey(nombreContacto)){
            System.out.println("El contacto"+ nombreContacto+" no existe");
            return;
        }
        //Validamos que el grupo al que se quiere ingresar el contacto exista en la lista de grupos
        if(!gruposContacto.contains(nombreGrupo)){
            System.out.println("El grupo "+nombreGrupo +" no existe");
            return;
        }
        //Traemos el objeto contacto que esta almacenado en la lista de contactos
        Contacto contacto = almacenarContactos.get(nombreContacto);
        //Traemos con contactos que se encuentran almacenados en el grupo ingresado por el usuario
        List<Contacto> contactosDelGrupo = listaDeGrupos.get(nombreGrupo);
        if(!contactosDelGrupo.contains(contacto)){ //validamos que el usuario que se quiere ingresar no exista en el grupo
            listaDeGrupos.get(nombreGrupo).add(contacto);
            System.out.println("Contacto agregado al grupo '"+nombreGrupo+"'");
        }else {
            System.out.println("El contacto ya se encuentra en el grupo "+ nombreGrupo);
        }
    }

    public void listarGrupos(){
        if(!gruposContacto.isEmpty()){
            for (String grupo : gruposContacto){
                System.out.println(grupo);
            }
        }else {
            System.out.println("Aun no hay grupos agregados");
        }
    }

    public void mostrarContactosPorGrupo(String nombreGrupo){
        if(gruposContacto.contains(nombreGrupo)){
            System.out.println("Contactos en '"+ nombreGrupo + "':");
            for (Contacto objeto:listaDeGrupos.get(nombreGrupo)){
                System.out.println(objeto);
            }
        }else{
            System.out.println("El grupo "+nombreGrupo+"no existe");
        }
    }
}
