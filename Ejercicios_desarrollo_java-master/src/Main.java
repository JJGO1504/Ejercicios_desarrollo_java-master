public class Main {
    public static int numeroPar(int n) {

        if (n % 2 == 0 && n > 1) {
            System.out.println("El numero es par ");
        } else {
            System.out.println("El numero no es par ");
        }

        return n;
    }

    public static int numeroPrimo(int nu) {

        if (nu % 2 == 0 && nu > 2) {
            System.out.println("El numero no es primo ");
        } else {
            System.out.println("El numero es  primo ");
        }

        return nu;
    }

    public static long factorial(int num) {
        long respuesta = 1;
        for (int i = 1; i <= num; i++) {
            respuesta = respuesta * i;
        }
        return respuesta;

    }

    public static int sumar(int e, int e2, int e3, int e4) {
        return e + e2 + e3 + e4;
    }

    public static int multiplicar(int o, int o2, int o3) {
        return o * o2 + o3;
    }

    public static int Mayor(int num1, int num2, int num3) {
        int mayor;
        if (num1 >= num2 && num1 >= num3) {
            mayor = num1;
        } else if (num2 >= num1 && num2 >= num3) {
            mayor = num2;
        } else {
            mayor = num3;
        }
        return mayor;
    }

    public static int digitos(int numeDig) {
        int suma = 0;
        while (numeDig > 0) {
            int digito = numeDig % 10;
            suma += digito;
            numeDig /= 10;
        }
        return suma;
    }

    public static String inverso(String numeroinv) {
        String inverso = new StringBuilder(numeroinv).reverse().toString();
        return inverso;
    }

    public static int vocales(String palabra) {
        int contador = 0;
        palabra = palabra.toLowerCase();
        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                contador++;
            }
        }
        return contador;
    }

    public static boolean Palindromo(String palabraNum) {
        palabraNum = palabraNum.toLowerCase();
        String invertida = new StringBuilder(palabraNum).reverse().toString();
        return palabraNum.equals(invertida);
    }

    public static String OrdenarTres(int a, int b, int c) {
        int temp;

        if (a > b) {
            temp = a;
            a = b;
            b = temp;
        }
        if (a > c) {
            temp = a;
            a = c;
            c = temp;
        }
        if (b > c) {
            temp = b;
            b = c;
            c = temp;
        }
        return a + ", " + b + ", " + c;
    }

    public static double CelsiusAFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static double FahrenheitACelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static int SumaPares(int numero) {
        int sumaPares = 0;
        for (int i = 2; i <= numero; i += 2) {
            sumaPares = sumaPares + i;
        }
        return sumaPares;
    }


    public static void main(String[] args) {
        System.out.println("-------------------");
        System.out.println(numeroPar(6));
        System.out.println("-------------------");
        System.out.println(numeroPrimo(2));
        System.out.println("-------------------");
        System.out.println(factorial(10));
        System.out.println("-------------------");
        int resultadosumar = sumar(12, 13, 15, 20);
        System.out.println(resultadosumar);
        System.out.println("-------------------");
        int resultadomultiplicar = multiplicar(10, 5, 20);
        System.out.println(resultadomultiplicar);
        System.out.println("-------------------");
        int resultadoMayor = Mayor(12, 35, 2);
        System.out.println(resultadoMayor);
        System.out.println("-------------------");
        int resultadodigitos = digitos(13245);
        System.out.println(resultadodigitos);
        System.out.println("-------------------");
        String resultadoinverso = inverso(String.valueOf(14259));
        System.out.println(resultadoinverso);
        System.out.println("-------------------");
        String mpalabra = "  hola como estas ";
        int resultadovocales = vocales(mpalabra);
        System.out.println("La palabra" + mpalabra + "tiene" + resultadovocales + "vocales");
        System.out.println("-------------------------");
        boolean ResultadoPalin = Palindromo("Radar");
        System.out.println("Es palindromo? : " + ResultadoPalin);
        System.out.println("-------------------------");
        String numerosOrdenados = OrdenarTres(2, 8, 5);
        System.out.println(numerosOrdenados);
        System.out.println("-------------------------");
        double tempF = CelsiusAFahrenheit(24);
        System.out.println("El numero ingresado en celsius son = " + tempF + " en Fahrenheit");
        double tempC = FahrenheitACelsius(77);
        System.out.println("EL  numero ingresado en  Fahrenheit son = " + tempC + " en Celsius");
        System.out.println("-------------------------");
        int ResultadoPares = SumaPares(10);
        System.out.println("Suma de pares hasta el numero ingresado es:  " + ResultadoPares);
        System.out.println("-------------------------");







    }


}

