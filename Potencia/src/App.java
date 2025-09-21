public class App {


     static int potencia (int a, int b){
        if (b == 0) return 1;  
        return a * potencia(a, b-1);
    }

    public static void main(String[] args) throws Exception {
        int a = 2;
        int b = 5;
        
        int resultado = potencia(a, b);
        System.out.println("El resultado es: " + resultado);
    }
}

