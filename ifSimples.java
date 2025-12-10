public class ifSimples {
    public static void main(String[] args) {
        double nota;
        
        java.util.Scanner
        Scanner = new java.util.Scanner(System.in);

        System.out.print("Digite a nota: ");
        nota = Scanner.nextInt();

        if(nota >= 90) {
            System.out.println("Parabéns");
            System.out.print("Conceito A");
        }
        else { 
            if (nota >= 80) {
            System.out.print("Conceito B");
            }
            else {
                if (nota >= 70) {
                    System.out.print("Conceito C");
                }
                else {
                    System.out.print("Reprovado");
                }
            }

        
        }
    Scanner.close();
    }
}