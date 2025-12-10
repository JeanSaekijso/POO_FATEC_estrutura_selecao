public class operadorTernario {
    public static void main(String[] args){
        int idade;

        java.util.Scanner
        Scanner = new java.util.Scanner(System.in);

        System.out.print("Quantos anos você tem? ");
        idade = Scanner.nextInt();

        String podeDirigir;
        podeDirigir = idade >=18 ? "Sim, você pode dirigir" : "Não, você não pode dirigir";
        System.out.print(podeDirigir);
        
        Scanner.close();
    }
}
