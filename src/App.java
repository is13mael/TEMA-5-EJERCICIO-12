public class App {
    public static void main(String[] args) throws Exception {
    try{
      System.out.println("Este programa muestra los n primeros numeros de la serie de Fibonacci.");
      int n = Integer.parseInt(System.console().readLine("Por favor, introduzca n: "));
      int i = 0;
      int a = 1;
      int b = 0;
      
      while (i < n) {
        System.out.print(b + " ");
        int c = a + b;
        a = b;
        b = c;
        i++;
      }
    }catch(NumberFormatException e){
        System.out.println("El número introducido no es válido.");
    }catch(Exception e){
        System.out.println("Ha ocurrido un error inesperado");
    }
}
}