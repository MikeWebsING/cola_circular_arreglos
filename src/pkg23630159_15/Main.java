/*
 * Proyecto: Implementación de Cola Circular Simple con Arreglos
 * Creado por: Miguel Macias
 * Fecha de Creación: 25 de julio de 2025
 * Descripción: Clase principal que demuestra la implementación de una Cola Circular Simple utilizando un arreglo estático.
 */
package pkg23630159_15;
import java.util.*;
public class Main {
    static Scanner num = new Scanner(System.in);
    static Scanner cad = new Scanner(System.in);
    static int Tmax = 3;
    static Herramienta[] Cola = new Herramienta[Tmax];
    static int FrenteCola = -1, FinalCola = -1;

    public static void InicializaCola() {
        FrenteCola = -1;
        FinalCola = -1;
    }

    public static boolean ColaVacia() {
        return FrenteCola == -1;
    }

    public static int TamCola() {
        if (ColaVacia()) {
            return 0;
        } else if (FrenteCola <= FinalCola) {
            return FinalCola - FrenteCola + 1;
        } else {
            return Tmax - FrenteCola + FinalCola + 1;
        }
    }

    public static boolean ColaLlena() {
        return TamCola() == Tmax;
    }

    public static void Encolar(Herramienta x) {
        if (ColaLlena()) {
            System.out.println("La cola está llena.");
            return;
        }
        if (ColaVacia()) {
            FrenteCola = 0;
        }
        FinalCola = (FinalCola + 1) % Tmax;
        Cola[FinalCola] = x;
    }

    public static void Imprime(Herramienta Aux) {
        System.out.print(Aux.getCodigo() + "\t");
        System.out.print(Aux.getNombre() + "\t");
        System.out.print(Aux.getExistencia() + "\t");
        System.out.print(Aux.getPrecio() + "\t");
        System.out.println(Aux.getEspecificacion() + "\t");
    }

    public static int Buscar(String nom) {
        if (ColaVacia()) {
            return -1;
        }
        for (int i = 0; i < Tmax; i++) {
            if (Cola[i].getNombre().equals(nom)) {
                return i;
            }
        }
        return -1;
    }

    public static void ConsultarElementosDeCola() {
        if (ColaVacia()) {
            System.out.println("Cola Vacia.");
            return;
        }
        System.out.println("A partir de que Codigo");
        String nom = cad.nextLine();
        int Inicio = Buscar(nom);
        if (Inicio == -1) {
            System.out.println("El  no existe");
            return;
        }
        System.out.println("codigo \tNombre \tExistencia \tPrecio \tEspec");
        for (int i = 0; i < TamCola(); i++) {
            int n = (Inicio + i) % Tmax;
            System.out.print(Cola[n].getCodigo() + "\t");
            System.out.print(Cola[n].getNombre() + "\t");
            System.out.print(Cola[n].getExistencia() + "\t");
            System.out.print(Cola[n].getPrecio() + "\t");
            System.out.println(Cola[n].getEspecificacion() + "\t");
           
        }
    }

    public static void Desencolar() {
        if (ColaVacia()) {
            System.out.println("Cola Vacia");
            return;
        }
        System.out.println("Elemento desencolado:");
        Imprime(Cola[FrenteCola]);

        if (FrenteCola == FinalCola) {
            InicializaCola();
        } else {
            FrenteCola++;
            if (FrenteCola == Tmax) {
                FrenteCola = 0;
            }
        }
    }

    public static void main(String[] args) {
        InicializaCola();
        int op = 0;
        while (op != 4) {
            System.out.println(" **** M  E  N  U ****  ");
            System.out.println("1. Encolar ");
            System.out.println("2. Desencolar ");
            System.out.println("3. Mostrar elementos");
            System.out.println("4. Terminar");
            op = num.nextInt();
            switch (op) {
                case 1:
                    System.out.println("Encolar ");
                    Herramienta x = new Herramienta();
                    System.out.println("Codigo");
                    x.setCodigo(num.nextInt());
                    System.out.println("Nombre");
                    x.setNombre(cad.nextLine());
                    System.out.println("Cantidad");
                    x.setExistencia(num.nextInt());
                    System.out.println("Precio");
                    x.setPrecio(num.nextFloat());
                    System.out.println("Especificacion");
                    x.setEspecificacion(cad.nextLine());
                    Encolar(x);
                    break;
                case 2:
                    System.out.println("Desencolar");
                    Desencolar();
                    break;
                case 3:
                    System.out.println("Mostrar elementos de cola");
                    ConsultarElementosDeCola();
                    break;
                case 4:
                    System.out.println("Terminar");
                    break;
            }
        }
    }
}
