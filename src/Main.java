import models.*;
import java.util.HashSet;
import java.util.Scanner;

public class Main {

    // Helpers
    public static void listarEmpresas(HashSet<Empresa> empresas) {
        System.out.println("=== Listado de empresas ===");
        if (empresas.isEmpty()) {
            System.out.println("No hay empresas.");
            return;
        }
        empresas.forEach(System.out::println);
    }

    public static Empresa buscarEmpresaPorId(HashSet<Empresa> empresas, int id) {
        return empresas.stream().filter(e -> e.getId() == id).findFirst().orElse(null);
    }

    public static Empresa buscarEmpresaPorNombre(HashSet<Empresa> empresas, String nombre) {
        return empresas.stream().filter(e -> e.getNombre().equalsIgnoreCase(nombre)).findFirst().orElse(null);
    }

    public static boolean actualizarCuilPorId(HashSet<Empresa> empresas, int id, String nuevoCuil) {
        Empresa e = buscarEmpresaPorId(empresas, id);
        if (e != null) {
            e.setCuil(nuevoCuil);
            return true;
        }
        return false;
    }

    public static boolean eliminarEmpresaPorId(HashSet<Empresa> empresas, int id) {
        return empresas.removeIf(e -> e.getId() == id);
    }

    public static void main(String[] args) {
        // --- Crear país, provincias, localidades, domicilios, sucursales y empresas
        // ---
        Pais argentina = new Pais("Argentina");

        Provincia bsAs = new Provincia("Buenos Aires", argentina);
        Provincia cordoba = new Provincia("Córdoba", argentina);
        argentina.agregarProvincia(bsAs);
        argentina.agregarProvincia(cordoba);

        Localidad caba = new Localidad("CABA", bsAs);
        Domicilio domCaba = new Domicilio("Av. Corrientes", 1234, caba);
        caba.agregarDomicilio(domCaba);
        bsAs.agregarLocalidad(caba);

        Localidad laPlata = new Localidad("La Plata", bsAs);
        Domicilio domLaPlata = new Domicilio("Calle 50", 500, laPlata);
        laPlata.agregarDomicilio(domLaPlata);
        bsAs.agregarLocalidad(laPlata);

        Localidad cordobaCap = new Localidad("Córdoba Capital", cordoba);
        Domicilio domCordobaCap = new Domicilio("San Martín", 100, cordobaCap);
        cordobaCap.agregarDomicilio(domCordobaCap);
        cordoba.agregarLocalidad(cordobaCap);

        Localidad villaCarlosPaz = new Localidad("Villa Carlos Paz", cordoba);
        Domicilio domCarlosPaz = new Domicilio("Belgrano", 200, villaCarlosPaz);
        villaCarlosPaz.agregarDomicilio(domCarlosPaz);
        cordoba.agregarLocalidad(villaCarlosPaz);

        Sucursal suc1 = new Sucursal(1, "Sucursal 1", domCaba);
        Sucursal suc2 = new Sucursal(2, "Sucursal 2", domLaPlata);
        Sucursal suc3 = new Sucursal(3, "Sucursal 3", domCordobaCap);
        Sucursal suc4 = new Sucursal(4, "Sucursal 4", domCarlosPaz);

        Empresa emp1 = new Empresa(101, "Empresa1", "20-12345678-9");
        emp1.agregarSucursal(suc1);
        emp1.agregarSucursal(suc2);

        Empresa emp2 = new Empresa(102, "Empresa2", "30-98765432-1");
        emp2.agregarSucursal(suc3);
        emp2.agregarSucursal(suc4);

        HashSet<Empresa> empresas = new HashSet<>();
        empresas.add(emp1);
        empresas.add(emp2);

        // --- INTERFAZ SIMPLE POR CONSOLA ---
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Mostrar todas las empresas");
            System.out.println("2. Buscar empresa por ID");
            System.out.println("3. Buscar empresa por nombre");
            System.out.println("4. Actualizar CUIL de empresa (por ID)");
            System.out.println("5. Eliminar empresa (por ID)");
            System.out.println("0. Salir");
            System.out.print("Elegí una opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    listarEmpresas(empresas);
                    break;
                case 2:
                    System.out.print("ID a buscar: ");
                    int idBuscar = Integer.parseInt(sc.nextLine());
                    Empresa encontrada = buscarEmpresaPorId(empresas, idBuscar);
                    System.out.println(encontrada != null ? encontrada : "Empresa no encontrada.");
                    break;
                case 3:
                    System.out.print("Nombre a buscar: ");
                    String nombre = sc.nextLine();
                    Empresa encontradaN = buscarEmpresaPorNombre(empresas, nombre);
                    System.out.println(encontradaN != null ? encontradaN : "Empresa no encontrada.");
                    break;
                case 4:
                    System.out.print("ID a actualizar: ");
                    int idAct = Integer.parseInt(sc.nextLine());
                    System.out.print("Nuevo CUIL: ");
                    String nuevoCuil = sc.nextLine();
                    boolean ok = actualizarCuilPorId(empresas, idAct, nuevoCuil);
                    System.out.println(ok ? "CUIL actualizado." : "Empresa no encontrada.");
                    break;
                case 5:
                    System.out.print("ID a eliminar: ");
                    int idElim = Integer.parseInt(sc.nextLine());
                    boolean eliminado = eliminarEmpresaPorId(empresas, idElim);
                    System.out.println(eliminado ? "Empresa eliminada." : "Empresa no encontrada.");
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
        sc.close();
    }
}
