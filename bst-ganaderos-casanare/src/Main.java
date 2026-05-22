import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArbolBST arbol = new ArbolBST();

        int op;

        do {

            System.out.println("\n===== GANADEROS CASANARE =====");
            System.out.println("1. Insertar");
            System.out.println("2. Modificar");
            System.out.println("3. Buscar");
            System.out.println("4. Inorden");
            System.out.println("5. Preorden");
            System.out.println("6. Postorden");
            System.out.println("7. Salir");
            System.out.print("Opcion: ");

            op = sc.nextInt();

            switch (op) {

                case 1:

                    System.out.print("Codigo ICA: ");
                    int c = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Raza: ");
                    String r = sc.nextLine();

                    System.out.print("Peso: ");
                    double p = sc.nextDouble();

                    System.out.print("Edad: ");
                    int e = sc.nextInt();

                    if (arbol.insertar(c, r, p, e)) {
                        System.out.println("Insertado");
                    } else {
                        System.out.println("Ya existe");
                    }

                    break;

                case 2:

                    System.out.print("Codigo actual: ");
                    int ca = sc.nextInt();

                    System.out.print("Nuevo codigo: ");
                    int cn = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Nueva raza: ");
                    String rn = sc.nextLine();

                    System.out.print("Nuevo peso: ");
                    double pn = sc.nextDouble();

                    System.out.print("Nueva edad: ");
                    int en = sc.nextInt();

                    if (arbol.modificar(ca, cn, rn, pn, en)) {
                        System.out.println("Modificado");
                    } else {
                        System.out.println("No encontrado");
                    }

                    break;

                case 3:

                    System.out.print("Codigo: ");
                    int cs = sc.nextInt();

                    NodoAnimal n = arbol.buscar(cs);

                    if (n != null) {
                        System.out.println(
                                n.getCodigoICA() + " " +
                                        n.getRaza() + " " +
                                        n.getPesoKg());
                    } else {
                        System.out.println("No existe");
                    }

                    break;

                case 4:
                    arbol.inorden();
                    break;

                case 5:
                    arbol.preorden();
                    break;

                case 6:
                    arbol.postorden();
                    break;

                case 7:
                    System.out.println("Fin");
                    break;
            }

        } while (op != 7);

        sc.close();
    }
}