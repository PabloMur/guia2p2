import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    /* 1.-Realizar un programa Java que declare una variable entera N y se le asigne
        un valor elegido por el usuario. A continuación escribe las instrucciones para que
        el programa realice lo siguiente: incrementar N en 77, reducir su valor a 3, duplicar su valor.
        Mostrar por pantalla los tres valores
    */

    public static void puntoUno(){
        int N;
        System.out.println("Ingrese un numero: ");
        N = sc.nextInt();
        System.out.println(N);
        N+=77;
        System.out.println(N);
        N = 3;
        System.out.println(N);
        N *= 2;
        System.out.println(N);
        System.out.println("Fin del ejercicio 1.");
    }

    /* 2.-Realizar un programa Java que declare una variable A de tipo entero, y le asigne un valor
          elegido por el usuario. A continuación mostrar un mensaje indicando si A es par o impar.
    */

    public static void puntoDos(){
        int A;
        System.out.println("Ingrese un numero: ");
        A = sc.nextInt();
        if(A % 2 == 0){
            System.out.println("El numero es par");
        }else{
            System.out.println("El numero es impar");
        }
    }

    /* 3.- Realizar un programa Java que declare una variable B de tipo entero
           y asignarle un valor elegido por el usuario. A continuación mostrar
           un mensaje indicando si el valor de B es positivo o negativo.
    */

    public static void puntoTres(){
        int B;
        System.out.println("Ingrese un numero: ");
        B = sc.nextInt();
        if(B > 0){
            System.out.println("El numero es positivo");
        }else{
            System.out.println("El numero es negativo");
        };
    }

    /* 4.- Realizar un programa Java que encuentre el valor ASCII de un carácter.
           Para ello, vamos a pedir un String al usuario y leer solo el primer carácter,
           esto lo lograremos con: char caracter = scanner.next().charAt(0);
    */
    public static void puntoCuatro(){
        char C;
        System.out.println("Ingrese un caracter: ");
        C = sc.next().charAt(0);
        System.out.println((int) C);
    }

    /* 5.- Realizar un programa Java que declare una variable C de tipo entero
           y le asigne un valor elegido por el usuario. A continuación mostrar un
           mensaje indicando si el valor de C es positivo o negativo, si es par o impar,
           si es múltiplo de 5, si es múltiplo de 10 y si es mayor o menor que 100.
    */

    public static String esPar(int n){
        return (n%2==0) ? "par" : "impar";
    }

    public static String polaridad(int n){
        return  (n > 0) ? "positivo" : "negativo";
    }

    public static String esMultiplo(int n, int comparador){
        return (n % comparador == 0) ? "es multiplo" : "no es multiplo";
    }

    public static void puntoCinco(){
        int C;
        System.out.println("Ingrese un numero entero: ");
        C = sc.nextInt();
        System.out.println(
                "El valor es positivo o negativo?: es " + polaridad(C)
        );
        System.out.println(
                "El valor es par?: es " + esPar(C)
        );
        System.out.println(
                "El valor es multipo de 5?: " + esMultiplo(C, 5)
        );
        System.out.println(
                "El valor es multiplo de 10?: " + esMultiplo(C, 10)
        );

        System.out.println(
                "El valor es mayor a 100?: " +  ((C > 100) ? "si": "no")
        );
    }

    /* 6.- Realizar un programa Java que lea un nombre y muestre por pantalla:
           “Buenos días, {NOMBRE}”.
    */
    public static void puntoSeis(){
        String C;
        System.out.println("Ingrese su nombre: ");
        sc.nextLine();
        C = sc.nextLine();
        System.out.println("Buenos dias, " + C);
    }

    /* 7.- Realizar un programa que pase una velocidad en Km/h a m/s. La velocidad se lee por teclado.
           Cálculo: velocidadMS = velocidadKm * 1000 / 3600;
    */

    public static void puntoSiete(){
        System.out.println("Ingrese una velocidad en Km/h: ");
        int velocidadKm = sc.nextInt();
        double mS = ((double) velocidadKm * 1000 / 3600);
        System.out.println("El resultado es: m/s " + mS);
    }

    /* 8.- Realizar un programa que lea por teclado un número
           de 3 cifras y muestra sus cifras por separado.
    */

    public static void puntoOcho(){
        int C;
        System.out.println("Ingrese un numero de tres cifras: ");
        C = sc.nextInt();
        String numParsed = String.valueOf(C);
        for(int i = 0; i < numParsed.length(); i++){
            System.out.println(numParsed.charAt(i));
        }
    }

    /* 9.- Realizar un programa que lea por teclado un número entero
           N de 5 cifras y muestre las cifras que ocupan posiciones impares.
    */
    public static void puntoNueve(){
        int N;
        System.out.println("Ingrese un numero de 5 cifras: ");
        N = sc.nextInt();
        String numParsed = String.valueOf(N);
        int largoNum = numParsed.length();

        for(int i = 0; i < largoNum; i++){
            if(numParsed.charAt(i) %2 != 0){
                System.out.println(numParsed.charAt(i));
            }
        }
    }
    /* 10.- Realizar un programa que lea por teclado tres
            números enteros H, M, S que contengan hora, minutos y
            segundos respectivamente, y compruebe si la hora que indican es una hora válida.
    */

    public static void puntoDiez(){
        int H,M,S;
        System.out.println("Ingrese las horas: ");
        H = sc.nextInt();
        System.out.println("Ingrese los minutos: ");
        M = sc.nextInt();
        System.out.println("Ingrese los segundos: ");
        S = sc.nextInt();
        String situacionH = (H < 24 && H > 0) ? "correcta" : "incorrecta";
        System.out.println("La hora está: " + situacionH);
        String situacionM = (M < 60 && M > 0) ? "correctos" : "incorrectos";
        System.out.println("Los minutos están: " +  situacionM);
        String situacionS = (S < 60 && S > 0) ? "correctos" : "incorrectos";
        System.out.println("Los segundos están: " +  situacionS);
    }

    /* 11.- Realizar un programa Java que pida por teclado el nombre, edad y salario de una persona,
            y muestra el salario dependiendo de:
                        Si es menor de 16 no tiene edad para trabajar
                        Entre 19 y 50 años el salario es un 5 por ciento más
                        Entre 51 y 60 años el salario es un 10 por ciento más
                        Si es mayor de 60 el salario es un 15 por ciento más
    */

    public static double aumentarSueldo(double sueldo, int porcentaje) {
        return sueldo + (sueldo * porcentaje / 100.0);
    }

    public static void puntoOnce() {
        String nombreUser;
        int edadUser;
        double salarioUser;

        System.out.println("Ingrese el nombre: ");
        sc.nextLine(); // limpiar buffer si antes usaste nextInt/nextDouble
        nombreUser = sc.nextLine();

        System.out.println("Ingrese la edad: ");
        edadUser = sc.nextInt();

        System.out.println("Ingrese el salario: ");
        salarioUser = sc.nextDouble();

        if (edadUser < 16) {
            System.out.println(nombreUser + " no tiene edad para trabajar.");
            return; // corta la ejecución del método
        } else if (edadUser >= 19 && edadUser <= 50) {
            salarioUser = aumentarSueldo(salarioUser, 5);
        } else if (edadUser >= 51 && edadUser <= 60) {
            salarioUser = aumentarSueldo(salarioUser, 10);
        } else if (edadUser > 60) {
            salarioUser = aumentarSueldo(salarioUser, 15);
        }

        System.out.printf("El salario actualizado de %s es: %.2f%n", nombreUser, salarioUser);
    }

    /* 12.- Realizar un programa Java que calcule el promedio de un arreglo de números enteros.
            Realizar variantes con arreglos ya inicializados e ingreso por teclado.
    */

    public static void puntoDoce() {
        int[] array = new int[5];
        int dim = 5;
        int val = 0;
        boolean seguirCargando = true;

        while (seguirCargando && val < dim) {
            System.out.println("Ingrese un número: ");
            array[val] = sc.nextInt();
            val++;

            if (val < dim) { // solo preguntar si queda espacio
                System.out.println("¿Desea agregar otro número? (1 = sí, 0 = no): ");
                int choice = sc.nextInt();
                seguirCargando = (choice == 1);
            }
        }

        // Mostrar los valores cargados
        System.out.println("Valores ingresados:");
        for (int i = 0; i < val; i++) {
            System.out.println(array[i]);
        }

        //sumamos todos los valores validos del arreglo
        int cantidadAcumulada = 0;
        for (int i = 0; i < val; i++) {
            cantidadAcumulada += array[i];
        }

        double promedio = (double)  cantidadAcumulada / val;
        System.out.println("El promedio es: " + promedio);
    }

    /* 13.- Realizar un programa Java que solicite un número al usuario y calcule la suma
            de todos los números naturales, hasta el número recibido inclusive.
    */

    public static void puntoTrece(){
        int num;
        int acumulador = 0;

        System.out.println("Ingrese un numero: ");
        num = sc.nextInt();

        for(int i = 0; i < num; i++){
            acumulador += i;
        }

        System.out.println("El resultado es: " + acumulador);
    }

    /* 14.- Realizar un programa Java que lea por teclado 20
            temperaturas correspondientes a un mes y calcule el máximo,
            el mínimo y el promedio. Utilizar un array double.
    */

    public static double encontrarMenor(double arr[], int dim){
        double menor = arr[0];
        for(int i = 1; i < dim; i++){
            if(arr[i] < menor){menor = arr[i];}
        }
        return menor;
    }

    public static double encontrarMayor(double arr[], int dim){
        double mayor = arr[0];
        for(int i = 1; i < dim; i++){
            if(arr[i] > mayor){mayor = arr[i];}
        }
        return mayor;
    }

    public static void puntoCatorce(){
        int dim = 20;
        double[] temperaturas = new double[dim];
        int suma = 0;

        for(int i = 0; i < dim; i++){
            System.out.println("Ingrese un temperatura: ");
            temperaturas[i] = sc.nextDouble();
            suma  += temperaturas[i];
        }

        //encontrar la temperatura minima, maxima y promedio;
        double menorTemperatura = encontrarMenor(temperaturas, dim);
        double mayorTemperatura = encontrarMayor(temperaturas, dim);
        double promedio = (double)  suma / dim;

        System.out.println("El promedio de las temperaturas es: " + promedio);
        System.out.println("La menor temperatura fue: " + menorTemperatura);
        System.out.println("La mayor temperatura fue: " + mayorTemperatura);
    }


    public static void main(String[] args) {
        int seguir = 1;

        do{
            System.out.println("Bienvenido a la guia 2 de programacion 2");
            System.out.println("1 .-  Ej 1  mostrar tres variables");
            System.out.println("2 .-  Ej 2  es par? es impar?");
            System.out.println("3 .-  Ej 3  es positivo/negativo");
            System.out.println("4 .-  Ej 4  valor ASCII de un caracter");
            System.out.println("5 .-  Ej 5  se ven varias cosas sobre un numero");
            System.out.println("6 .-  Ej 6  Saludar por nombre de usuario");
            System.out.println("7 .-  Ej 7  Pasar de km por hora a mts por segundo");
            System.out.println("8 .-  Ej 8  Mostrar numero de 3 cifras ");
            System.out.println("9 .-  Ej 9  Mostrar solo cifras pares");
            System.out.println("10.-  Ej 10 Checkear un horario");
            System.out.println("11.-  Ej 11 Aumentar sueldos");
            System.out.println("12.-  Ej 12 Calcular Promedio");
            System.out.println("13.-  Ej 13 Sumar numeros que componen el ingresado");
            System.out.println("14.-  Ej 14 Manipular temperaturas");
            System.out.println("0 .-  Salir");
            System.out.println("Ingrese una opcion: ");
            int opcion = sc.nextInt();

            switch (opcion){
                case 1:{
                    puntoUno();
                    break;
                }
                case 2:{
                    puntoDos();
                    break;
                }
                case 3:{
                    puntoTres();
                    break;
                }
                case 4:{
                    puntoCuatro();
                    break;
                }
                case 5:{
                    puntoCinco();
                    break;
                }
                case 6:{
                    puntoSeis();
                    break;
                }
                case 7:{
                    puntoSiete();
                    break;
                }
                case 8:{
                    puntoOcho();
                    break;
                }
                case 9:{
                    puntoNueve();
                    break;
                }
                case 10:{
                    puntoDiez();
                    break;
                }
                case 11:{
                    puntoOnce();
                    break;
                }
                case 12:{
                    puntoDoce();
                    break;
                }
                case 13:{
                    puntoTrece();
                    break;
                }
                case 14:{
                    puntoCatorce();
                    break;
                }
                case 0:{
                    System.out.println("Saliendo...");
                    break;
                }
                default:{
                    System.out.println("Ingrese una opcion válida: .");
                    break;
                }
            }
        }while(seguir == 1);
    }
}