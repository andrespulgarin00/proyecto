import javax.swing.JOptionPane;

public class Guia1JOptionPane {
    public static void main(String[] args) { ejecutarMenuGuia1(); }

    public static void ejecutarMenuGuia1() {
        while (true) {
            String opcion = JOptionPane.showInputDialog(
                "=== GUIA 1: 29 EJERCICIOS DE JAVA ===\n" +
                "CONDICIONALES (1-10)\n" +
                "1. Positivo, negativo o cero\n2. Par o impar\n3. Validar edad\n" +
                "4. Calculadora con switch\n5. Año bisiesto\n6. Clasificar nota\n" +
                "7. Mayor de tres numeros y empates\n8. Descuento por compra\n" +
                "9. Login basico\n10. Calcular y clasificar IMC\n\n" +
                "CICLOS Y ARREGLOS (11-29)\n" +
                "11. Numeros del 1 al 50\n12. Numeros del 50 al 1\n" +
                "13. Pares del 1 al 100\n14. Impares del 1 al 100 (while)\n" +
                "15. Suma del 1 al 100\n16. Suma de impares del 1 al 50\n" +
                "17. Tabla del 7\n18. Tablas del 1 al 10\n" +
                "19. Contar multiplos de 10 hasta 200\n20. Divisibles entre 3 y 5\n" +
                "21. Factorial\n22. Imprimir arreglo de 10 numeros\n" +
                "23. Suma de arreglo\n24. Mayor de arreglo\n25. Menor de arreglo\n" +
                "26. Contar apariciones en arreglo\n27. Cuadrado 6x6\n" +
                "28. Primeros 20 numeros y sus cubos\n29. Caracteres de una cadena\n\n" +
                "0. Volver al menu principal"
            );
            if (opcion == null || opcion.equals("0")) return;
            try {
                int n = Integer.parseInt(opcion);
                switch (n) {
                    case 1: ejercicio1(); break; case 2: ejercicio2(); break;
                    case 3: ejercicio3(); break; case 4: ejercicio4(); break;
                    case 5: ejercicio5(); break; case 6: ejercicio6(); break;
                    case 7: ejercicio7(); break; case 8: ejercicio8(); break;
                    case 9: ejercicio9(); break; case 10: ejercicio10(); break;
                    case 11: ejercicio11(); break; case 12: ejercicio12(); break;
                    case 13: ejercicio13(); break; case 14: ejercicio14(); break;
                    case 15: ejercicio15(); break; case 16: ejercicio16(); break;
                    case 17: ejercicio17(); break; case 18: ejercicio18(); break;
                    case 19: ejercicio19(); break; case 20: ejercicio20(); break;
                    case 21: ejercicio21(); break; case 22: ejercicio22(); break;
                    case 23: ejercicio23(); break; case 24: ejercicio24(); break;
                    case 25: ejercicio25(); break; case 26: ejercicio26(); break;
                    case 27: ejercicio27(); break; case 28: ejercicio28(); break;
                    case 29: ejercicio29(); break;
                    default: JOptionPane.showMessageDialog(null, "Selecciona un ejercicio entre 1 y 29.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada invalida. Debes ingresar un numero valido.");
            }
        }
    }

    private static int leerInt(String mensaje) { return Integer.parseInt(JOptionPane.showInputDialog(mensaje)); }
    private static double leerDouble(String mensaje) { return Double.parseDouble(JOptionPane.showInputDialog(mensaje)); }
    private static void mostrar(String mensaje) { JOptionPane.showMessageDialog(null, mensaje); }

    private static void ejercicio1() {
        int n = leerInt("Ingresa un numero entero:");
        if (n > 0) mostrar("El numero es POSITIVO.");
        else if (n < 0) mostrar("El numero es NEGATIVO.");
        else mostrar("El numero es CERO.");
    }
    private static void ejercicio2() {
        int n = leerInt("Ingresa un numero entero:");
        mostrar(n % 2 == 0 ? "El numero es PAR." : "El numero es IMPAR.");
    }
    private static void ejercicio3() {
        int edad = leerInt("Ingresa tu edad:");
        if (edad < 0) mostrar("Edad invalida.");
        else if (edad >= 18) mostrar("Puede ingresar.");
        else mostrar("Acceso denegado.");
    }
    private static void ejercicio4() {
        double a = leerDouble("Primer numero:");
        double b = leerDouble("Segundo numero:");
        String op = JOptionPane.showInputDialog("Operador (+, -, *, /):");
        if (op == null) return;
        switch (op) {
            case "+": mostrar("Resultado: " + (a + b)); break;
            case "-": mostrar("Resultado: " + (a - b)); break;
            case "*": mostrar("Resultado: " + (a * b)); break;
            case "/": if (b == 0) mostrar("No se puede dividir entre cero."); else mostrar("Resultado: " + (a / b)); break;
            default: mostrar("Operador no valido.");
        }
    }
    private static void ejercicio5() {
        int anio = leerInt("Ingresa un año:");
        boolean bisiesto = anio % 4 == 0 && (anio % 100 != 0 || anio % 400 == 0);
        mostrar(anio + (bisiesto ? " es bisiesto." : " no es bisiesto."));
    }
    private static void ejercicio6() {
        int nota = leerInt("Ingresa una nota entre 0 y 100:");
        if (nota < 0 || nota > 100) mostrar("Nota fuera del rango permitido.");
        else if (nota >= 90) mostrar("Excelente");
        else if (nota >= 80) mostrar("Bueno");
        else if (nota >= 70) mostrar("Aceptable");
        else if (nota >= 60) mostrar("Insuficiente");
        else mostrar("Reprobado");
    }
    private static void ejercicio7() {
        int a = leerInt("Primer numero:"); int b = leerInt("Segundo numero:"); int c = leerInt("Tercer numero:");
        if (a == b && b == c) mostrar("Los tres numeros son iguales: " + a);
        else if (a == b && a > c) mostrar("Empate: el mayor es " + a + " (primer y segundo numero).");
        else if (a == c && a > b) mostrar("Empate: el mayor es " + a + " (primer y tercer numero).");
        else if (b == c && b > a) mostrar("Empate: el mayor es " + b + " (segundo y tercer numero).");
        else mostrar("El mayor es: " + Math.max(a, Math.max(b, c)));
    }
    private static void ejercicio8() {
        double compra = leerDouble("Valor de la compra:");
        if (compra < 0) { mostrar("El valor no puede ser negativo."); return; }
        double porcentaje = compra > 500000 ? 0.20 : compra > 200000 ? 0.15 : compra > 100000 ? 0.10 : 0;
        double descuento = compra * porcentaje;
        mostrar(String.format("Valor original: $%.2f\nDescuento (%.0f%%): $%.2f\nTotal: $%.2f", compra, porcentaje * 100, descuento, compra - descuento));
    }
    private static void ejercicio9() {
        String usuario = JOptionPane.showInputDialog("Usuario:");
        if (usuario == null) return;
        String clave = JOptionPane.showInputDialog("Contraseña:");
        if ("admin".equals(usuario) && "1234".equals(clave)) mostrar("Bienvenido.");
        else mostrar("Credenciales incorrectas.");
    }
    private static void ejercicio10() {
        double peso = leerDouble("Peso en kilogramos:"); double altura = leerDouble("Altura en metros:");
        if (peso <= 0 || altura <= 0) { mostrar("Peso y altura deben ser mayores que cero."); return; }
        double imc = peso / (altura * altura);
        String categoria = imc < 18.5 ? "Bajo peso" : imc < 25 ? "Normal" : imc < 30 ? "Sobrepeso" : "Obesidad";
        mostrar(String.format("IMC: %.2f\nClasificacion: %s", imc, categoria));
    }
    private static void ejercicio11() {
        StringBuilder s = new StringBuilder(); for (int i = 1; i <= 50; i++) s.append(i).append(" "); mostrar(s.toString());
    }

    private static int[] crearArregloSecuencial(int cantidad) { int[] datos = new int[cantidad]; for (int i = 0; i < cantidad; i++) datos[i] = i + 1; return datos; }
    private static void ejercicio12() {
        int[] datos = crearArregloSecuencial(50); StringBuilder s = new StringBuilder();
        for (int i = datos.length - 1; i >= 0; i--) s.append(datos[i]).append(" "); mostrar(s.toString());
    }
    private static void ejercicio13() {
        int[] datos = crearArregloSecuencial(100); StringBuilder s = new StringBuilder();
        for (int n : datos) if (n % 2 == 0) s.append(n).append(" "); mostrar(s.toString());
    }
    private static void ejercicio14() {
        int[] datos = crearArregloSecuencial(100); StringBuilder s = new StringBuilder(); int i = 0;
        while (i < datos.length) { if (datos[i] % 2 != 0) s.append(datos[i]).append(" "); i++; } mostrar(s.toString());
    }
    private static void ejercicio15() {
        int[] datos = crearArregloSecuencial(100); int suma = 0;
        for (int n : datos) suma += n; mostrar("La suma del 1 al 100 es: " + suma);
    }
    private static void ejercicio16() {
        int[] datos = crearArregloSecuencial(50); int suma = 0;
        for (int n : datos) if (n % 2 != 0) suma += n; mostrar("La suma de los impares del 1 al 50 es: " + suma);
    }
    private static void ejercicio17() {
        StringBuilder s = new StringBuilder("Tabla del 7:\n"); for (int i = 1; i <= 10; i++) s.append("7 x ").append(i).append(" = ").append(7 * i).append("\n"); mostrar(s.toString());
    }
    private static void ejercicio18() {
        StringBuilder s = new StringBuilder();
        for (int t = 1; t <= 10; t++) { s.append("Tabla del ").append(t).append(":\n"); for (int m = 1; m <= 10; m++) s.append(t).append(" x ").append(m).append(" = ").append(t * m).append("\n"); s.append("\n"); }
        mostrar(s.toString());
    }
    private static void ejercicio19() {
        int contador = 0; for (int i = 1; i <= 200; i++) if (i % 10 == 0) contador++;
        mostrar("Cantidad de multiplos de 10 entre 1 y 200: " + contador);
    }
    private static void ejercicio20() {
        StringBuilder s = new StringBuilder("Numeros divisibles entre 3 y 5 simultaneamente:\n");
        for (int i = 1; i <= 100; i++) if (i % 3 == 0 && i % 5 == 0) s.append(i).append(" "); mostrar(s.toString());
    }
    private static void ejercicio21() {
        int n = leerInt("Ingresa un numero entero entre 0 y 20:");
        if (n < 0 || n > 20) { mostrar("Ingresa un valor entre 0 y 20 para evitar desbordamiento."); return; }
        long factorial = 1; for (int i = 1; i <= n; i++) factorial *= i; mostrar(n + "! = " + factorial);
    }
    private static int[] arregloEjemplo() { return new int[] {18, 45, 7, 92, 31, 14, 60, 3, 27, 50}; }
    private static String textoArreglo(int[] datos) { StringBuilder s = new StringBuilder("Arreglo: "); for (int n : datos) s.append(n).append(" "); return s.toString(); }
    private static void ejercicio22() { int[] datos = arregloEjemplo(); mostrar(textoArreglo(datos)); }
    private static void ejercicio23() { int[] datos = arregloEjemplo(); int suma = 0; for (int n : datos) suma += n; mostrar(textoArreglo(datos) + "\nSuma: " + suma); }
    private static void ejercicio24() { int[] datos = arregloEjemplo(); int mayor = datos[0]; for (int n : datos) if (n > mayor) mayor = n; mostrar(textoArreglo(datos) + "\nMayor: " + mayor); }
    private static void ejercicio25() { int[] datos = arregloEjemplo(); int menor = datos[0]; for (int n : datos) if (n < menor) menor = n; mostrar(textoArreglo(datos) + "\nMenor: " + menor); }
    private static void ejercicio26() {
        int[] datos = arregloEjemplo(); int buscado = leerInt("Arreglo: " + textoArreglo(datos) + "\nNumero que deseas buscar:"); int contador = 0;
        for (int n : datos) if (n == buscado) contador++; mostrar("El numero " + buscado + " aparece " + contador + " vez/veces.");
    }
    private static void ejercicio27() {
        StringBuilder s = new StringBuilder(); for (int f = 0; f < 6; f++) { for (int c = 0; c < 6; c++) s.append("* "); s.append("\n"); } mostrar(s.toString());
    }
    private static void ejercicio28() {
        StringBuilder s = new StringBuilder("Numero | Cubo\n"); for (int i = 1; i <= 20; i++) s.append(i).append(" | ").append(i * i * i).append("\n"); mostrar(s.toString());
    }
    private static void ejercicio29() {
        String cadena = JOptionPane.showInputDialog("Escribe una cadena de texto:"); if (cadena == null) return;
        StringBuilder s = new StringBuilder(); for (int i = 0; i < cadena.length(); i++) s.append(cadena.charAt(i)).append("\n"); mostrar(s.toString());
    }
}
