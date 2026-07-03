import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args){
        Agenda nuevaAgenda = new Agenda();
        String nombreIngresado;
        String nombreGrupo;
        int seleccion = 0;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("=================Agenda de contactos================\n" +
                                "               1. Agregar contacto.\n" +
                                "               2. Buscar contacto.\n" +
                                "               3. Eliminar contacto.\n" +
                                "               4. Listar todos los contactos.\n" +
                                "               5. Agregar grupo.\n" +
                                "               6. Agregar contacto al grupo.\n" +
                                "               7. Listar grupos.\n" +
                                "               8. Mostrar contactos por grupo.\n" +
                                "               9. Salir"
            );
            System.out.println("====================================================\n");
            System.out.print("Elige una opción:");
            seleccion = sc.nextInt();
            sc.nextLine();
            switch (seleccion){
                case 1:
                    String telefonoIngrsado;
                    String correoIngrsado;
                    System.out.println("--- AGREGAR CONTACTO ---\n");
                    System.out.print("Nombre: ");
                    nombreIngresado = sc.nextLine();
                    System.out.print("Teléfono: ");
                    telefonoIngrsado = sc.nextLine();
                    System.out.print("Email: ");
                    correoIngrsado = sc.nextLine();
                    Contacto contactoNuevo = new Contacto(
                            nombreIngresado, telefonoIngrsado, correoIngrsado
                    );
                    nuevaAgenda.agregarContacto(contactoNuevo);
                    break;
                case 2:
                    System.out.println("--- BUSCAR CONTACTO ---\n");
                    System.out.print("Nombre: ");
                    nombreIngresado = sc.nextLine();
                    nuevaAgenda.buscarContacto(nombreIngresado);
                    break;
                case 3:
                    System.out.println("--- ELIMINAR CONTACTO ---\n");
                    System.out.print("Nombre del contacto: ");
                    nombreIngresado = sc.nextLine();
                    nuevaAgenda.eliminarContacto(nombreIngresado);
                    break;
                case 4:
                    System.out.println("--- LISTA DE CONTACTOS ---\n");
                    nuevaAgenda.listarContactos();
                    break;
                case 5:
                    System.out.println("--- AGREGAR GRUPO ---\n");
                    System.out.print("Nombre del grupo: ");
                    nombreGrupo = sc.nextLine();
                    nuevaAgenda.agregarGrupo(nombreGrupo);
                    break;
                case 6:
                    System.out.println("--- AGREGAR CONTACTO A GRUPO ---\n");
                    System.out.print("Nombre del contacto: ");
                    nombreIngresado = sc.nextLine();
                    System.out.print("Nombre del grupo: ");
                    nombreGrupo = sc.nextLine();
                    nuevaAgenda.agregarContactoAGrupo(nombreIngresado, nombreGrupo);
                    break;
                case 7:
                    System.out.println("--- LISTAR GRUPOS ---\n");
                    nuevaAgenda.listarGrupos();
                    break;
                case 8:
                    System.out.println("--- CONTACTOS POR GRUPO ---");
                    System.out.print("Nombre del grupo: ");
                    nombreGrupo = sc.nextLine();
                    nuevaAgenda.mostrarContactosPorGrupo(nombreGrupo);
                    break;
                case 9:
                    System.out.println("--- SALIR ---");
                    System.out.println("Saliendo de la agenda");
                    break;
                default:
                    System.out.println("\nPor favor seleccione una opción correcta (1-9) ");
                    break;
            }
        }while (seleccion!=9);
        sc.close();
    }
}
