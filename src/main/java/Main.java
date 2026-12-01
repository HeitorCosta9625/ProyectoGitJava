public class Main {
    public static void main(String[] args) {
        IO.println("Hola desde MAIN!");

        int resultado = sumar(3,5);
        IO.println("La suma es: " + resultado);
    }
    public static int sumar(int a,int b){
        return a + b;
    }
}
